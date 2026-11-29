package store.intent.zerodevelop.util;

public class Version {
    public int major;
    public int minor;
    public int patch;

    public Version(int major, int minor, int patch) {
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }

    public boolean isOlder(Version compare) {
        if (compare.major < this.major) {
            return true;
        }
        if (compare.minor < this.minor) {
            return true;
        }
        return compare.patch < this.patch;
    }

    public boolean isEqual(Version compare) {
        return compare.getMajor() == this.major && compare.getMinor() == this.minor && compare.getPatch() == this.patch;
    }

    public boolean isNewer(Version compare) {
        if (compare.major > this.major) {
            return true;
        }
        if (compare.minor > this.minor) {
            return true;
        }
        return compare.patch > this.patch;
    }

    public int getMajor() {
        return this.major;
    }

    public void setMajor(int major) {
        this.major = major;
    }

    public int getMinor() {
        return this.minor;
    }

    public void setMinor(int minor) {
        this.minor = minor;
    }

    public int getPatch() {
        return this.patch;
    }

    public void setPatch(int patch) {
        this.patch = patch;
    }

    public String toString() {
        return "Version [" + this.getVersion() + "]";
    }

    public String getVersion() {
        return String.valueOf(this.major) + "." + this.minor + "." + this.patch;
    }
}

