package tools;
import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import java.io.File;

public class CheckImplementors {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/input/fused_gboard.apk");
        for (int i = 1; i <= 4; i++) {
            String dex = i == 1 ? "classes.dex" : ("classes" + i + ".dex");
            var smaliDex = DexFileFactory.loadDexEntry(apkFile, dex, true, Opcodes.getDefault());
            for (var cd : smaliDex.getDexFile().getClasses()) {
                for (String iface : cd.getInterfaces()) {
                    if (iface.contains("TextRecognizer")) {
                        System.out.println(dex + ": " + cd.getType() + " implements " + iface);
                    }
                }
            }
        }
    }
}
