package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.KWj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0233KWj implements 2r7 {
    public FbUserSession A00;
    public 7l8 A01;
    public MigColorScheme A02;

    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r39, Object obj, Object obj2) {
        7lD r5 = (7lD) obj;
        boolean zA1Y = ANS.A1Y(r39, r5);
        Context context = r39.A0B;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        ImmutableList immutableList = r5.A00;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableList.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = ((7lC) it.next()).A08;
            if (charSequence != null) {
                arrayListA0z.add(charSequence);
            }
        }
        ArrayList arrayListA02 = 39B.A02(arrayListA0z);
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            arrayListA02.add(Ay4.A01(it2.next().toString()));
        }
        2tT r10 = (2tT) 190.A03(131079);
        ArrayList arrayListA03 = 39B.A02(immutableList);
        Iterator it3 = immutableList.iterator();
        while (it3.hasNext()) {
            arrayListA03.add(((7lC) it3.next()).A0A.toString());
        }
        return new GbG(KAx.A01(r39, this, r5, 32), (View.OnClickListener) null, (View.OnClickListener) null, fbUserSession, (1Jx) null, 1Rt.A02, (2QF) null, (2QF) null, (20V) null, (20V) null, (HCN) null, (HCN) null, (HCN) null, migColorScheme, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, r10.A03(arrayListA03), 4HW.A0x(context, Integer.valueOf(immutableList.size()), 2132018102), (Float) null, (Integer) null, (Integer) null, (Integer) null, obj2 instanceof Integer ? (Integer) obj2 : null, (String) null, arrayListA02, zA1Y, zA1Y);
    }
}
