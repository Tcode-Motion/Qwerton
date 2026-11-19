package tools;

import com.android.tools.smali.dexlib2.DexFileFactory;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.DexFile;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

public class UpdateClassesDex {
    public static void main(String[] args) throws Exception {
        File apkFile = new File("02-MY-KEYBOARD/scratch/Qwerton_pre_ocr.apk");
        File newDexFile = new File("02-MY-KEYBOARD/scratch/build_ocr/dex_out/classes.dex");
        File outFile = new File("02-MY-KEYBOARD/scratch/classes_patched.dex");

        Opcodes opcodes = Opcodes.getDefault();
        var origSmali = DexFileFactory.loadDexEntry(apkFile, "classes.dex", true, opcodes);
        DexFile newDex = DexFileFactory.loadDexFile(newDexFile, opcodes);

        Map<String, ClassDef> newMap = new LinkedHashMap<>();
        for (ClassDef cd : newDex.getClasses()) {
            newMap.put(cd.getType(), cd);
        }

        Map<String, ClassDef> finalMap = new LinkedHashMap<>();
        int replacedCount = 0;
        for (ClassDef cd : origSmali.getDexFile().getClasses()) {
            if (newMap.containsKey(cd.getType())) {
                finalMap.put(cd.getType(), newMap.get(cd.getType()));
                System.out.println("Replaced class in classes.dex: " + cd.getType());
                replacedCount++;
            } else {
                finalMap.put(cd.getType(), cd);
            }
        }
        int addedCount = 0;
        for (ClassDef cd : newDex.getClasses()) {
            if (!finalMap.containsKey(cd.getType())) {
                finalMap.put(cd.getType(), cd);
                System.out.println("Added new class in classes.dex: " + cd.getType());
                addedCount++;
            }
        }

        System.out.println("Total classes in classes.dex: " + finalMap.size() + " (replaced: " + replacedCount + ")");
        DexPool pool = new DexPool(opcodes);
        for (ClassDef cd : finalMap.values()) {
            pool.internClass(cd);
        }
        pool.writeTo(new FileDataStore(outFile));
        System.out.println("Successfully wrote: " + outFile.getAbsolutePath() + " (" + outFile.length() + " bytes)");
    }
}
