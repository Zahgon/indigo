package com.obsidiandynamics.indigo.util;

@FunctionalInterface
public interface JvmVersionProvider {

    final class JvmVersion implements Comparable<JvmVersion> {

        public final int major;

        public final int minor;

        public final int update;

        public final int build;

        public JvmVersion(int major, int minor, int update, int build) {
            this.major = major;
            this.minor = minor;
            this.update = update;
            this.build = build;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compareTo(JvmVersion o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    final class DefaultProvider implements JvmVersionProvider {

        private final String versionStr;

        public DefaultProvider() {
            this(System.getProperty("java.version"));
        }

        public DefaultProvider(String versionStr) {
            this.versionStr = versionStr;
        }

        @Override
        public JvmVersion get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static JvmVersion parse(String versionStr) {
            final String[] versionFrags = versionStr.split("\\.|_");
            final int major = Integer.parseInt(versionFrags[0]);
            final int minor = versionFrags.length > 1 ? Integer.parseInt(versionFrags[1]) : 0;
            final int update = versionFrags.length > 2 ? Integer.parseInt(versionFrags[2]) : 0;
            final int build = versionFrags.length > 3 ? Integer.parseInt(versionFrags[3]) : 0;
            return new JvmVersion(major, minor, update, build);
        }
    }

    JvmVersion get();
}
