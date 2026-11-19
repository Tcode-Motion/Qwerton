package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import java.io.File;

public class DumpTextRecognizer {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        var smaliDex = DexFileFactory.loadDexEntry(apkFile, "classes3.dex", true, Opcodes.getDefault());
        for (ClassDef cd : smaliDex.getDexFile().getClasses()) {
            if (cd.getType().equals("Lcom/google/mlkit/vision/text/TextRecognizer;")) {
                System.out.println("=== " + cd.getType() + " ===");
                System.out.println("Superclass: " + cd.getSuperclass());
                for (String iface : cd.getInterfaces()) {
                    System.out.println("Interface: " + iface);
                }
                for (Method m : cd.getMethods()) {
                    System.out.println("Method: " + m.getName() + " params=" + m.getParameters() + " -> " + m.getReturnType());
                }
            }
        }
    }
}
