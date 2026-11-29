package baritone.pathing;

import baritone.api.BaritoneSetting;
import baritone.api.BaritoneSettings;
import intent.zeroday.util.BlockUtilHelper;
import intent.zeroday.util.ClientUtil;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3i;

public final class SettingsUtil {
    private static Pattern settingValuePattern;
    private static Path txtPath;

    public static final String resolveString6(BaritoneSetting baritoneSetting) throws IllegalStateException {
        if (baritoneSetting.getName().equals("logger")) {
            return "logger";
        }
        Inner2 inner2 = Inner2.resolveSettingsUtilInner2(baritoneSetting.getType());
        if (inner2 == null) {
            throw new IllegalStateException("Missing " + baritoneSetting.getValueClass() + " " + baritoneSetting.getName());
        }
        return baritoneSetting.getName() + " " + inner2.resolveString(new Inner3(baritoneSetting, null), baritoneSetting.value);
    }

    public static final synchronized void writeBaritoneSettings(BaritoneSettings baritoneSettings) {
        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(txtPath, new OpenOption[0])) {
            for (BaritoneSetting baritoneSetting : (List<BaritoneSetting>)SettingsUtil.resolveList(baritoneSettings)) {
                bufferedWriter.write(String.valueOf(SettingsUtil.resolveString6(baritoneSetting)) + "\n");
            }
        }
        catch (Exception exception) {
            System.out.println("Exception thrown while saving Baritone settings!");
            exception.printStackTrace();
        }
    }

    static {
        txtPath = Minecraft.getMinecraft().mcDataDir.toPath().resolve("baritone").resolve("settings.txt");
        settingValuePattern = Pattern.compile("^(?<setting>[^ ]+) +(?<value>.+)");
    }

    private static final void writeBaritoneSettings2(BaritoneSettings baritoneSettings, String str) {
        Matcher matcher = settingValuePattern.matcher(str);
        if (!matcher.matches()) {
            System.out.println("Invalid syntax in setting file: " + str);
            return;
        }
        String toLowerCase = matcher.group("setting").toLowerCase();
        String group = matcher.group("value");
        try {
            SettingsUtil.handleBaritoneSettings(baritoneSettings, toLowerCase, group);
        }
        catch (Exception exception) {
            System.out.println("Unable to parse line " + str);
            exception.printStackTrace();
        }
    }

    public static final List resolveList(BaritoneSettings baritoneSettings) {
        ArrayList list = new ArrayList();
        for (BaritoneSetting<?, String> baritoneSetting : baritoneSettings.allSettings) {
            if (baritoneSetting.value == null) {
                System.out.println("NULL SETTING?" + baritoneSetting.getName());
                continue;
            }
            if (baritoneSetting.getName().equals("logger") || baritoneSetting.value == baritoneSetting.defaultValue) continue;
            list.add(baritoneSetting);
        }
        return list;
    }

    public static final void writeBaritoneSettings3(BaritoneSettings baritoneSettings) {
        try {
            SettingsUtil.writePath(txtPath, (String str) -> SettingsUtil.writeBaritoneSettings2(baritoneSettings, str));
        }
        catch (NoSuchFileException noSuchFileException) {
            System.out.println("Baritone settings file not found, resetting.");
        }
        catch (Exception exception) {
            System.out.println("Exception while reading Baritone settings, some settings may be reset to default values!");
            exception.printStackTrace();
        }
    }

    private static final void writePath(Path path, Consumer<String> consumer) throws IOException {
        try (BufferedReader bufferedReader = Files.newBufferedReader(path)) {
            String readLine;
            while ((readLine = bufferedReader.readLine()) != null) {
                if (readLine.isEmpty() || SettingsUtil.canAcceptString(readLine)) continue;
                consumer.accept(readLine);
            }
        }
    }

    private static final boolean canAcceptString(String str) {
        return str.startsWith("#") || str.startsWith("//");
    }

    public static final void handleBaritoneSettings(BaritoneSettings baritoneSettings, String str, String str2) throws IllegalStateException, NumberFormatException {
        Inner2 inner2;
        Object t;
        BaritoneSetting<?, String> baritoneSetting = baritoneSettings.byLowerName.get(str);
        if (baritoneSetting == null) {
            throw new IllegalStateException("No setting by that name");
        }
        Class<?> valueClass = baritoneSetting.getValueClass();
        if (!valueClass.isInstance(t = (inner2 = Inner2.resolveSettingsUtilInner2(baritoneSetting.getType())).resolveObject(new Inner3(baritoneSetting, null), str2))) {
            throw new IllegalStateException(inner2 + " parser returned incorrect type, expected " + valueClass + " got " + t + " which is " + t.getClass());
        }
        ((BaritoneSetting)baritoneSetting).value = t;
    }

    public static interface Inner1<T> {
        public String resolveString(Inner3 inner4, T t2);

        public T resolveObject(Inner3 inner5, String str);

        public boolean canAcceptType(Type type2);
    }

    public static enum Inner2 implements Inner1
    {
        DOUBLE_TYPE(Double.class, Double::parseDouble),
        BOOLEAN_TYPE(Boolean.class, Boolean::parseBoolean),
        INTEGER(Integer.class, Integer::parseInt),
        FLOAT_TYPE(Float.class, Float::parseFloat),
        LONG_TYPE(Long.class, Long::parseLong),
        ENUM_FACING(EnumFacing.class, EnumFacing::byName),
        COLOR(Color.class, Inner2::resolveColor, Inner2::resolveString4),
        VEC3I(Vec3i.class, Inner2::resolveVec3i, Inner2::resolveString3),
        BLOCK(Block.class, Inner2::resolveBlock, BlockUtilHelper::resolveString),
        ITEM(Item.class, Inner2::resolveItem, Inner2::resolveString2),
        LIST{

            @Override
            public boolean canAcceptType(Type type) {
                return List.class.isAssignableFrom(ClientUtil.resolveClass((Type)type));
            }

            @Override
            public Object resolveObject(Inner3 inner3, String str) {
                Type type = ((ParameterizedType)Inner3.resolveBaritoneSetting(inner3).getType()).getActualTypeArguments()[0];
                Inner2 inner2 = Inner2.resolveSettingsUtilInner2(type);
                return Arrays.stream(str.split(",")).map(str2 -> inner2.resolveObject(inner3, str2)).collect(Collectors.toList());
            }

            @Override
            public String resolveString(Inner3 inner3, Object target) {
                Type type = ((ParameterizedType)Inner3.resolveBaritoneSetting(inner3).getType()).getActualTypeArguments()[0];
                Inner2 inner2 = Inner2.resolveSettingsUtilInner2(type);
                return ((List<?>)target).stream().map(capture423of -> inner2.resolveString(inner3, capture423of)).collect(Collectors.joining(","));
            }
        };

        private transient Function<String, Object> function;
        private transient Function<Object, String> function2;
        private transient Class<?> componentRef;

        @Override
        public boolean canAcceptType(Type type) {
            return type instanceof Class && this.componentRef.isAssignableFrom((Class)type);
        }

        private Inner2() {
            this.componentRef = null;
            this.function = null;
            this.function2 = null;
        }

        private static final Color resolveColor(String str) {
            return new Color(Integer.parseInt(str.split(",")[0]), Integer.parseInt(str.split(",")[1]), Integer.parseInt(str.split(",")[2]));
        }

        private static final String resolveString2(Item item) {
            return ((ResourceLocation)Item.itemRegistry.getNameForObject(item)).toString();
        }

        private <T> Inner2(Class<T> targetClass, Function<String, T> function) {
            this(targetClass, function, Object::toString);
        }

        private static final Block resolveBlock(String str) {
            return BlockUtilHelper.resolveBlock2((String)str.trim());
        }

        private static final String resolveString3(Vec3i vec3i) {
            return String.valueOf(vec3i.getX()) + "," + vec3i.getY() + "," + vec3i.getZ();
        }

        public String resolveString(Inner3 inner3, Object target) {
            return this.function2.apply(target);
        }

        public Object resolveObject(Inner3 inner3, String str) {
            Object apply = this.function.apply(str);
            Objects.requireNonNull(apply);
            return apply;
        }

        private static final String resolveString4(Color color) {
            return String.valueOf(color.getRed()) + "," + color.getGreen() + "," + color.getBlue();
        }

        private <T> Inner2(Class<T> componentRef, Function<String, T> function, Function<T, String> function2) {
            this.componentRef = componentRef;
            this.function = function::apply;
            this.function2 = target -> Inner2.resolveString5(function2, target);
        }

        private static final String resolveString5(Function function, Object target) {
            return (String)function.apply(target);
        }

        private static final boolean canAcceptType2(Type type, Inner2 inner2) {
            return inner2.canAcceptType(type);
        }

        Inner2(Inner2 inner2) {
            this();
        }

        private static final Item resolveItem(String str) {
            return Item.getByNameOrId((String)str.trim());
        }

        private static final Vec3i resolveVec3i(String str) {
            return new Vec3i(Integer.parseInt(str.split(",")[0]), Integer.parseInt(str.split(",")[1]), Integer.parseInt(str.split(",")[2]));
        }

        public static final Inner2 resolveSettingsUtilInner2(Type type) {
            return Arrays.stream(Inner2.values()).filter(inner6 -> Inner2.canAcceptType2(type, inner6)).findFirst().orElse(null);
        }
    }

    public static final class Inner3 {
        private transient BaritoneSetting<?, String> baritoneSetting;

        Inner3(BaritoneSetting baritoneSetting, Inner3 inner3) {
            this(baritoneSetting);
        }

        private BaritoneSetting<?, String> getBaritoneSetting() {
            return this.baritoneSetting;
        }

        static final BaritoneSetting resolveBaritoneSetting(Inner3 inner3) {
            return inner3.getBaritoneSetting();
        }

        private Inner3(BaritoneSetting<?, String> baritoneSetting) {
            this.baritoneSetting = baritoneSetting;
        }
    }
}

