package X;

import android.app.Dialog;
import android.os.Handler;
import java.util.Iterator;
import java.util.Objects;
import java.util.Stack;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5262Mko {
    public static Stack A00;

    public static Dialog A00(String str) {
        C4317MKo c4317MKo;
        A01();
        Stack stack = A00;
        if (stack == null || (c4317MKo = (C4317MKo) stack.peek()) == null) {
            return null;
        }
        String str2 = c4317MKo.A01;
        Handler handler = UwP.A00;
        if (Objects.equals(str, str2)) {
            return (Dialog) c4317MKo.A02.get();
        }
        return null;
    }

    public static void A01() {
        Stack stack;
        Stack stack2 = A00;
        if (stack2 != null) {
            int size = stack2.size();
            while (true) {
                size--;
                stack = A00;
                if (size < 0) {
                    break;
                }
                Object obj = stack.get(size);
                obj.getClass();
                if (((C4317MKo) obj).A02.get() == null) {
                    A00.removeElementAt(size);
                }
            }
            if (stack.empty()) {
                A00 = null;
            }
        }
    }

    public static void A02(Dialog dialog) {
        Stack stack = A00;
        if (stack != null) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                Object obj = ((C4317MKo) it.next()).A02.get();
                if (obj == null || obj == dialog) {
                    it.remove();
                }
            }
        }
    }

    public static void A03(Dialog dialog, String str, int i) {
        A01();
        Stack stack = A00;
        if (stack == null) {
            stack = new Stack();
            A00 = stack;
        }
        C4317MKo c4317MKo = new C4317MKo();
        c4317MKo.A00 = i;
        c4317MKo.A02 = 18k.A10(dialog);
        c4317MKo.A01 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        stack.push(c4317MKo);
    }
}
