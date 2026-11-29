package net.minecraft.client.resources.model;

import com.google.common.base.Optional;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraftforge.client.model.IModelPart;
import net.minecraftforge.client.model.IModelState;
import net.minecraftforge.client.model.ITransformation;
import net.minecraftforge.client.model.TRSRTransformation;
import net.optifine.reflect.Reflector;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public enum ModelRotation implements IModelState, ITransformation
{
    X0_Y0(0, 0),
    X0_Y90(0, 90),
    X0_Y180(0, 180),
    X0_Y270(0, 270),
    X90_Y0(90, 0),
    X90_Y90(90, 90),
    X90_Y180(90, 180),
    X90_Y270(90, 270),
    X180_Y0(180, 0),
    X180_Y90(180, 90),
    X180_Y180(180, 180),
    X180_Y270(180, 270),
    X270_Y0(270, 0),
    X270_Y90(270, 90),
    X270_Y180(270, 180),
    X270_Y270(270, 270);

    private static final Map<Integer, ModelRotation> mapRotations = Maps.<Integer, ModelRotation>newHashMap();
    private final int combinedXY;
    private final Matrix4f matrix4d;
    private final int quartersX;
    private final int quartersY;

    private static int combineXY(int value, int value2)
    {
        return value * 360 + value2;
    }

    private ModelRotation(int value, int value2)
    {
        this.combinedXY = combineXY(value, value2);
        this.matrix4d = new Matrix4f();
        Matrix4f matrix4f = new Matrix4f();
        matrix4f.setIdentity();
        Matrix4f.rotate((float)(-value) * 0.017453292F, new Vector3f(1.0F, 0.0F, 0.0F), matrix4f, matrix4f);
        this.quartersX = MathHelper.abs_int(value / 90);
        Matrix4f matrix4f1 = new Matrix4f();
        matrix4f1.setIdentity();
        Matrix4f.rotate((float)(-value2) * 0.017453292F, new Vector3f(0.0F, 1.0F, 0.0F), matrix4f1, matrix4f1);
        this.quartersY = MathHelper.abs_int(value2 / 90);
        Matrix4f.mul(matrix4f1, matrix4f, this.matrix4d);
    }

    public Matrix4f getMatrix4d()
    {
        return this.matrix4d;
    }

    public EnumFacing rotateFace(EnumFacing facing)
    {
        EnumFacing enumfacing = facing;

        for (int i = 0; i < this.quartersX; ++i)
        {
            enumfacing = enumfacing.rotateAround(EnumFacing.Axis.X);
        }

        if (enumfacing.getAxis() != EnumFacing.Axis.Y)
        {
            for (int j = 0; j < this.quartersY; ++j)
            {
                enumfacing = enumfacing.rotateAround(EnumFacing.Axis.Y);
            }
        }

        return enumfacing;
    }

    public int rotateVertex(EnumFacing facing, int vertexIndex)
    {
        int i = vertexIndex;

        if (facing.getAxis() == EnumFacing.Axis.X)
        {
            i = (vertexIndex + this.quartersX) % 4;
        }

        EnumFacing enumfacing = facing;

        for (int j = 0; j < this.quartersX; ++j)
        {
            enumfacing = enumfacing.rotateAround(EnumFacing.Axis.X);
        }

        if (enumfacing.getAxis() == EnumFacing.Axis.Y)
        {
            i = (i + this.quartersY) % 4;
        }

        return i;
    }

    public static ModelRotation getModelRotation(int value, int value2)
    {
        return (ModelRotation)mapRotations.get(Integer.valueOf(combineXY(MathHelper.normalizeAngle(value, 360), MathHelper.normalizeAngle(value2, 360))));
    }

    public Optional<TRSRTransformation> apply(Optional <? extends IModelPart > p_apply_1_)
    {
        return (Optional)Reflector.call(Reflector.ForgeHooksClient_applyTransform, new Object[] {this.getMatrix(), p_apply_1_});
    }

    public javax.vecmath.Matrix4f getMatrix()
    {
        if (Reflector.ForgeHooksClient_getMatrix.exists())
        {
            return (javax.vecmath.Matrix4f)Reflector.call(Reflector.ForgeHooksClient_getMatrix, new Object[] {this});
        }
        else
        {
            Matrix4f matrix4f = this.getMatrix4d();
            javax.vecmath.Matrix4f vecMatrix = new javax.vecmath.Matrix4f();
            vecMatrix.m00 = matrix4f.m00;
            vecMatrix.m01 = matrix4f.m01;
            vecMatrix.m02 = matrix4f.m02;
            vecMatrix.m03 = matrix4f.m03;
            vecMatrix.m10 = matrix4f.m10;
            vecMatrix.m11 = matrix4f.m11;
            vecMatrix.m12 = matrix4f.m12;
            vecMatrix.m13 = matrix4f.m13;
            vecMatrix.m20 = matrix4f.m20;
            vecMatrix.m21 = matrix4f.m21;
            vecMatrix.m22 = matrix4f.m22;
            vecMatrix.m23 = matrix4f.m23;
            vecMatrix.m30 = matrix4f.m30;
            vecMatrix.m31 = matrix4f.m31;
            vecMatrix.m32 = matrix4f.m32;
            vecMatrix.m33 = matrix4f.m33;
            return vecMatrix;
        }
    }

    public EnumFacing rotate(EnumFacing p_rotate_1_)
    {
        return this.rotateFace(p_rotate_1_);
    }

    public int rotate(EnumFacing p_rotate_1_, int p_rotate_2_)
    {
        return this.rotateVertex(p_rotate_1_, p_rotate_2_);
    }

    static {
        for (ModelRotation modelrotation : values())
        {
            mapRotations.put(Integer.valueOf(modelrotation.combinedXY), modelrotation);
        }
    }
}
