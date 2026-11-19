package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import java.io.File;

public class DumpTasks {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        try (java.util.zip.ZipFile zf = new java.util.zip.ZipFile(apkFile)) {
            for (int i = 1; i <= 10; i++) {
                String entryName = i == 1 ? "classes.dex" : "classes" + i + ".dex";
                if (zf.getEntry(entryName) == null) continue;
                var smaliDex = DexFileFactory.loadDexEntry(apkFile, entryName, true, Opcodes.getDefault());
                for (var cd : smaliDex.getDexFile().getClasses()) {
                    if ("Lmek;".equals(cd.getSuperclass())) {
                        System.out.println("Subclass of Lmek: " + cd.getType() + " (" + entryName + ")");
                    }
                }
            }
        }
    }
}
