package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import java.io.File;

public class VerifyMlkitConstructors {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes3.dex", true, Opcodes.getDefault());
        for (var cd : smaliDex.getDexFile().getClasses()) {
            String t = cd.getType();
            if (t.equals("Laahx;") || t.equals("Laahw;") || t.equals("Laahy;") || t.equals("Laaem;")) {
                System.out.println("=== " + t + " ===");
                for (var m : cd.getMethods()) {
                    if (m.getName().equals("<init>")) {
                        System.out.println("  <init>" + m.getParameters());
                    }
                }
            }
        }
    }
}
