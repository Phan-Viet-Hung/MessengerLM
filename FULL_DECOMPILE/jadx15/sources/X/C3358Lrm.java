package X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lrm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3358Lrm extends 1NX {
    public static final CallerContext A05 = CallerContext.A0A("MultiServicesRowComponent");
    public FbUserSession A00;
    public 1Rt A01;
    public List A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r18) {
        String strA01;
        boolean z;
        csz.A0q(r18, 0);
        Iterator it = this.A02.iterator();
        int i = 0;
        while (it.hasNext()) {
            String str = ((C6237N7q) it.next())._servicePhotoUri;
            if (str != null) {
                09E.A04(str);
                i++;
            }
        }
        1PS r7 = r18.A0D;
        C3731Lxq c3731Lxq = new C3731Lxq();
        C2587LfK c2587LfK = new C2587LfK(c3731Lxq, r7, 0);
        c2587LfK.A00 = c3731Lxq;
        c2587LfK.A01 = r7;
        boolean z2 = this.A04;
        2RU r1 = 1Rq.A04(r7, z2 ? 2132870110 : 2132870104);
        Context context = r7.A0B;
        List list = this.A02;
        r1.A2K(AbstractC5264Mkq.A02(context, list));
        c2587LfK.A23(r1.A24());
        if (z2 || this.A03) {
            strA01 = AbstractC5264Mkq.A01(context, list);
        } else if (list.size() == 1) {
            C6237N7q c6237N7q = (C6237N7q) list.get(0);
            int i2 = c6237N7q.serviceDurationInSeconds;
            String str2 = c6237N7q._displayPrice;
            csz.A0p(str2);
            boolean z3 = c6237N7q.durationEnable;
            boolean z4 = c6237N7q.isDurationVaries;
            String strA0x = str2.length() == 0 ? "" : 4HW.A0x(context, str2, 2132037620);
            strA01 = AbstractC5264Mkq.A00(context, i2, z3, z4);
            if (strA01.length() != 0 && strA0x.length() != 0) {
                strA01 = Fv4.A0l(context, strA01, strA0x, 2132034160);
            }
        } else {
            String strA02 = AbstractC5264Mkq.A01(context, list);
            Iterator it2 = list.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                i3 += ((C6237N7q) it2.next()).serviceDurationInSeconds;
            }
            boolean z5 = list instanceof Collection;
            if (!z5 || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = true;
                        break;
                    }
                    if (!((C6237N7q) it3.next()).durationEnable) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
            boolean z6 = false;
            if (!z5 || !list.isEmpty()) {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    if (((C6237N7q) it4.next()).isDurationVaries) {
                        z6 = true;
                        break;
                    }
                }
            }
            strA01 = AbstractC5264Mkq.A00(context, i3, z, z6);
            if (strA02.length() != 0) {
                strA01 = Fv4.A0l(context, strA01, strA02, 2132034160);
            }
        }
        if (strA01.length() != 0) {
            2RU r2 = 1Rq.A04(r7, z2 ? 2132870117 : 2132870111);
            r2.A2K(strA01);
            r2.A1B(2132410368);
            r2.A2B(1);
            r2.A2I(TextUtils.TruncateAt.END);
            c2587LfK.A23(r2.A24());
        }
        if (i > 0) {
            int i4 = z2 ? 2 : 3;
            C1827LGt c1827LGt = new C1827LGt(r7);
            c1827LGt.A04 = MD3.A03;
            c1827LGt.A06 = new LI4();
            c1827LGt.A02 = EnumC4090MBk.LEVEL_3;
            c1827LGt.A05 = MD4.A02;
            c1827LGt.A03 = z2 ? ME4.A05 : ME4.A06;
            c1827LGt.A0B = true;
            ImmutableList.Builder builder = ImmutableList.builder();
            List list2 = this.A02;
            Iterator it5 = list2.iterator();
            int i5 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    int size = list2.size();
                    if (size > i4 || i5 >= size) {
                        break;
                        break;
                    }
                    LI0 li0 = new LI0(r7);
                    li0.A0V("");
                    C4278MJb c4278MJb = new C4278MJb();
                    c4278MJb.A00 = li0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add(c4278MJb);
                    break;
                }
                C6237N7q c6237N7q2 = (C6237N7q) it5.next();
                if (i5 >= i4) {
                    break;
                }
                String str3 = c6237N7q2._servicePhotoUri;
                if (str3 != null) {
                    09E.A04(str3);
                    LI0 li1 = new LI0(r7);
                    String str4 = c6237N7q2._servicePhotoUri;
                    li1.A04 = str4 == null ? null : 09E.A04(str4);
                    C4278MJb c4278MJb2 = new C4278MJb();
                    c4278MJb2.A00 = li1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add(c4278MJb2);
                    i5++;
                }
            }
            c1827LGt.A08 = 393.A00(builder);
            c1827LGt.A0A = Integer.valueOf(z2 ? 9 : 7);
            int size2 = list.size();
            if (size2 <= i4 && i < size2) {
                size2++;
            }
            if (size2 < 0) {
                ((AbstractC5347Mmr) c1827LGt).A00 = true;
            }
            c1827LGt.A00 = size2;
            c1827LGt.A0N(2J8.A06, 2132410368);
            c2587LfK.A00.A00 = Fv7.A0O(c1827LGt.A0D(A05));
            c2587LfK.A00.A02 = 2JS.A04;
        }
        20X r3 = this.A01;
        if (r3 == null) {
            r3 = 1Rt.A02;
        }
        ArrayList arrayListA0z = 001.A0z();
        c2587LfK.A0B();
        C3731Lxq c3731Lxq2 = c2587LfK.A00;
        if (c3731Lxq2 != null) {
            arrayListA0z.add(c3731Lxq2);
        }
        return Fv5.A0d(r3, arrayListA0z, false);
    }
}
