package oop_project;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

// حفظ البيانات في ملف علشان تفضل موجودة بعد قفل البرنامج
final class DataStore {

    static final File FILE = new File(System.getProperty("juice.data",
            System.getProperty("user.home") + File.separator + "juice_shop_data.dat"));

    private DataStore() {
    }

    // كل القوايم اللي بتتحفظ (الترتيب مهم)
    private static List<ArrayList<?>> lists() {
        List<ArrayList<?>> all = new ArrayList<>();
        all.add(Main.userNames);
        all.add(Main.userEmails);
        all.add(Main.userPhones);
        all.add(Main.userPasswords);
        all.add(Main.userIsAdmin);
        all.add(Main.menuJuiceKeys);
        all.add(Main.menuJuiceNames);
        all.add(Main.menuJuiceCategories);
        all.add(Main.menuJuicePrices);
        all.add(Main.menuJuiceDescriptions);
        all.add(Main.menuJuiceAvailable);
        all.add(Main.orderIds);
        all.add(Main.orderCustomers);
        all.add(Main.orderDates);
        all.add(Main.orderTotals);
        all.add(Main.orderStatuses);
        all.add(Main.orderEmails);
        all.add(Main.orderLines);
        all.add(Main.orderReceipts);
        all.add(Main.pendingOrderIds);
        all.add(Main.feedbackList);
        return all;
    }

    static void save() {
        File temp = new File(FILE.getPath() + ".tmp");
        try {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(temp))) {
                out.writeInt(Main.lastOrderId);
                out.writeInt(Main.nextJuiceNumber);
                for (ArrayList<?> list : lists()) {
                    out.writeObject(list);
                }
            }
            Files.move(temp.toPath(), FILE.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Could not save data: " + e.getMessage());
        }
    }

    // بترجع false لو مفيش بيانات محفوظة
    @SuppressWarnings("unchecked")
    static boolean load() {
        if (!FILE.exists()) {
            return false;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            int lastOrderId = in.readInt();
            int nextJuiceNumber = in.readInt();
            List<ArrayList<?>> target = lists();
            List<ArrayList<Object>> loaded = new ArrayList<>();
            for (int i = 0; i < target.size(); i++) {
                loaded.add((ArrayList<Object>) in.readObject());
            }
            for (int i = 0; i < target.size(); i++) {
                ArrayList<Object> list = (ArrayList<Object>) target.get(i);
                list.clear();
                list.addAll(loaded.get(i));
            }
            Main.lastOrderId = lastOrderId;
            Main.nextJuiceNumber = nextJuiceNumber;
            return true;
        } catch (IOException | ClassNotFoundException e) {
            // ملف تالف: نحتفظ بنسخة منه ونبدأ من جديد
            FILE.renameTo(new File(FILE.getPath() + ".broken"));
            System.err.println("Could not read saved data: " + e.getMessage());
            return false;
        }
    }
}
