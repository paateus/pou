package com.google.common.io;

import com.google.common.base.StandardSystemProperty;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class TempFileCreator {
    public static final TempFileCreator a = b();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class JavaIoCreator extends TempFileCreator {
        private JavaIoCreator() {
            super();
        }

        @Override // com.google.common.io.TempFileCreator
        public File a(String str) {
            return File.createTempFile(str, null, null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class JavaNioCreator extends TempFileCreator {
        public static final FileAttribute b = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------"));
        public static final FileAttribute c = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));

        private JavaNioCreator() {
            super();
        }

        @Override // com.google.common.io.TempFileCreator
        public File a(String str) {
            return java.nio.file.Files.createTempFile(Paths.get(StandardSystemProperty.JAVA_IO_TMPDIR.f(), new String[0]), str, null, c).toFile();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ThrowingCreator extends TempFileCreator {
        private ThrowingCreator() {
            super();
        }

        @Override // com.google.common.io.TempFileCreator
        public File a(String str) throws IOException {
            throw new IOException("Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().");
        }
    }

    public static TempFileCreator b() throws ClassNotFoundException {
        try {
            try {
                Class.forName("java.nio.file.Path");
                return new JavaNioCreator();
            } catch (ClassNotFoundException unused) {
                return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new ThrowingCreator() : new JavaIoCreator();
            }
        } catch (ClassNotFoundException unused2) {
            return new ThrowingCreator();
        } catch (IllegalAccessException unused3) {
            return new ThrowingCreator();
        } catch (NoSuchFieldException unused4) {
            return new ThrowingCreator();
        }
    }

    public abstract File a(String str);

    private TempFileCreator() {
    }
}
