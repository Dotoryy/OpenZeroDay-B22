package intent.zeroday.command;

public abstract class Command {
   public abstract String getDescription(long timestampMs);

   public abstract void execute(String str, String[] textArr, String str2) throws Exception;

   public abstract String getSyntax();

   public abstract String getName();
}
