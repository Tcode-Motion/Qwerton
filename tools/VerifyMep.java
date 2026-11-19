package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import java.io.File;

public class VerifyMep {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes.dex", true, Opcodes.getDefault());
        for (var cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Lmep;")) {
                System.out.println("Lmep superclass: " + cd.getSuperclass());
                for (var m : cd.getMethods()) {
                    if (m.getName().equals("q") || m.getName().equals("k") || m.getName().equals("a")) {
                        System.out.println("  " + m.getName() + m.getParameters() + " -> " + m.getReturnType());
                    }
                }
            }
        }
    }
}
