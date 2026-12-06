package X;

import android.content.res.Resources;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.LpM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3208LpM extends 1NX {
    public ImmutableList A00;

    public static ArrayList A03(List list, int i) {
        ArrayList arrayList = new ArrayList();
        Object obj = list.get(i);
        if (obj != null) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public 1Jx render(2Gk r33) {
        Resources resourcesA04 = Fv3.A0N(r33).A04();
        int i = resourcesA04.getDisplayMetrics().widthPixels;
        20X r5 = 1Rt.A02;
        1Rt r21 = 2H1.A0L(2H1.A02(r5), Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        ImmutableList immutableList = this.A00;
        if (!immutableList.isEmpty()) {
            arrayListA0z.add(new 2IP(2QL.A0D(2QL.A06(r5), ANT.A0U((int) (AbstractC1600L6t.A01(i) - 4al.A02(resourcesA04, 60.0f)))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, A03(immutableList, 0), false));
        }
        if (immutableList.size() > 1) {
            arrayListA0z.add(new 2IP(2QL.A0J(2QL.A06(r5), AbstractC1600L6t.A0Z((int) (AbstractC1600L6t.A01(i) - 4al.A02(resourcesA04, 102.0f))), Fv4.A0d(4al.A02(resourcesA04, 112.0f))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, A03(immutableList, 1), false));
        }
        if (immutableList.size() > 2) {
            arrayListA0z.add(new 2IP(2QL.A0J(2QL.A06(r5), AbstractC1600L6t.A0Z((int) AbstractC1600L6t.A01(i)), Fv4.A0d(4al.A02(resourcesA04, 96.0f))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, A03(immutableList, 2), false));
        }
        if (immutableList.size() > 3) {
            arrayListA0z.add(new 2IP(2QL.A0J(2QL.A06(r5), AbstractC1600L6t.A0Z((int) (AbstractC1600L6t.A01(i) - 4al.A02(resourcesA04, 148.0f))), Fv4.A0d(4al.A02(resourcesA04, 32.0f))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, A03(immutableList, 3), false));
        }
        if (immutableList.size() > 4) {
            arrayListA0z.add(new 2IP(2QL.A0J(2QL.A06(r5), AbstractC1600L6t.A0Z((int) (AbstractC1600L6t.A01(i) + 4al.A02(resourcesA04, 48.0f))), Fv4.A0d(4al.A02(resourcesA04, 16.0f))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, A03(immutableList, 4), false));
        }
        arrayListA0z.add(new 2JV(Fv5.A0U(r5, 220), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        return new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
