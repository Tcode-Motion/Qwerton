package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import java.io.File;

public class DumpInputImage {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes3.dex", true, Opcodes.getDefault());
        for (var cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Laahs;")) {
                System.out.println("=== Laahs; ===");
                for (var m : cd.getMethods()) {
                    System.out.println("  Method " + m.getName() + " -> " + m.getReturnType());
                }
                for (var f : cd.getFields()) {
                    System.out.println("  Field " + f.getName() + " : " + f.getType());
                }
            }
        }
    }
}
