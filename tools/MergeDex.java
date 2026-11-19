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

public class MergeDex {
    public static void main(String[] args) throws Exception {
        File origFile = new File("02-MY-KEYBOARD/scratch/classes5_original.dex");
        File newFile = new File("02-MY-KEYBOARD/scratch/build_ocr/dex_out/classes.dex");
        File outFile = new File("02-MY-KEYBOARD/scratch/classes5_merged.dex");

        Opcodes opcodes = Opcodes.getDefault();
        DexFile origDex = DexFileFactory.loadDexFile(origFile, opcodes);
        DexFile newDex = DexFileFactory.loadDexFile(newFile, opcodes);

        Map<String, ClassDef> map = new LinkedHashMap<>();
        for (ClassDef cd : origDex.getClasses()) {
            map.put(cd.getType(), cd);
        }
        for (ClassDef cd : newDex.getClasses()) {
            map.put(cd.getType(), cd);
        }

        System.out.println("Total classes after merge: " + map.size());
        DexPool pool = new DexPool(opcodes);
        for (ClassDef cd : map.values()) {
            pool.internClass(cd);
        }
        pool.writeTo(new FileDataStore(outFile));
        System.out.println("Successfully wrote merged dex: " + outFile.getAbsolutePath() + " (size: " + outFile.length() + ")");
    }
}
