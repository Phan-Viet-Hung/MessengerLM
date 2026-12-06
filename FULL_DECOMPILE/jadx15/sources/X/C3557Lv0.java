package X;

import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3557Lv0 extends 1NX {
    public final int A00;
    public final int A01;
    public final Interpolator A02;
    public final 391 A03;
    public final Vtz A04;
    public final Message A05;
    public final ImmutableList A06;
    public final boolean A07;
    public final FbUserSession A08;
    public final 2nA A09;

    public C3557Lv0(FbUserSession fbUserSession, 391 r3, Vtz vtz, Message message, ImmutableList immutableList, int i, boolean z) {
        csz.A0f(message);
        this.A08 = fbUserSession;
        this.A03 = r3;
        this.A05 = message;
        this.A06 = immutableList;
        this.A01 = i;
        this.A04 = vtz;
        this.A07 = z;
        this.A02 = BtC.A00;
        this.A00 = 300;
        this.A09 = (2nA) 195.A02(164372);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final C2354Lad A03(C2354Lad c2354Lad, C3557Lv0 c3557Lv0, ImmutableList immutableList, int i, boolean z) throws 0S4 {
        ImmutableList immutableListA0z;
        java.util.Map map;
        float f;
        C2477Lcl c2477Lcl;
        C2477Lcl c2477Lcl2;
        long time = new Date().getTime();
        float f2 = (i * 20) + 12;
        if (c2354Lad != null) {
            java.util.Map map2 = c2354Lad.A04;
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            Iterator itA17 = 001.A17(map2);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                if (!((C2477Lcl) entryA1A.getValue()).A03) {
                    002.A0j(linkedHashMapA13, entryA1A);
                }
            }
            immutableListA0z = 001.A0z();
            ImmutableList immutableList2 = c3557Lv0.A06;
            DPY dpyA0V = 18l.A0V(immutableList2);
            while (dpyA0V.hasNext()) {
                BuY buY = (BuY) dpyA0V.next();
                if (linkedHashMapA13.containsKey(buY.A01) && (AbstractC1600L6t.A0A(buY, immutableListA0z) == i || immutableListA0z.size() == linkedHashMapA13.size())) {
                    break;
                }
            }
            if (immutableListA0z.size() > 1) {
                ct4.A28(immutableListA0z, new fQ4(linkedHashMapA13, 4));
            }
            if (immutableListA0z.size() < i) {
                DPY dpyA0V2 = 18l.A0V(immutableList2);
                while (dpyA0V2.hasNext()) {
                    BuY buY2 = (BuY) dpyA0V2.next();
                    if (!linkedHashMapA13.containsKey(buY2.A01) && AbstractC1600L6t.A0A(buY2, immutableListA0z) == i) {
                        break;
                    }
                }
            }
        } else {
            immutableListA0z = c3557Lv0.A06.subList(0, i);
            csz.A0a(immutableListA0z);
        }
        HashMap mapA12 = 001.A12();
        Iterator it = immutableListA0z.iterator();
        int i2 = 0;
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                HashMap mapA13 = 001.A12();
                if (c2354Lad != null && (map = c2354Lad.A04) != null) {
                    LinkedHashMap linkedHashMapA14 = 18k.A13();
                    Iterator itA18 = 001.A17(map);
                    while (itA18.hasNext()) {
                        java.util.Map.Entry entryA1A2 = 001.A1A(itA18);
                        if (!mapA12.containsKey(entryA1A2.getKey())) {
                            002.A0j(linkedHashMapA14, entryA1A2);
                        }
                    }
                    Iterator itA15 = 001.A15(linkedHashMapA14);
                    while (itA15.hasNext()) {
                        java.util.Map.Entry entryA1A3 = 001.A1A(itA15);
                        Object key = entryA1A3.getKey();
                        C2477Lcl c2477Lcl3 = (C2477Lcl) entryA1A3.getValue();
                        for (Object obj2 : immutableList) {
                            if (csz.areEqual(((BuY) obj2).A01, key)) {
                                if (obj2 == null) {
                                    break;
                                }
                                float f3 = c2477Lcl3.A00;
                                if (f3 >= f2) {
                                    break;
                                }
                                mapA12.put(key, new C2477Lcl(c2477Lcl3.A01, f3, i, true));
                                break;
                            }
                        }
                    }
                }
                int size = immutableList.size() - mapA12.size();
                C2354Lad c2354Lad2 = new C2354Lad();
                c2354Lad2.A00 = i;
                c2354Lad2.A02 = immutableList;
                c2354Lad2.A04 = mapA12;
                c2354Lad2.A03 = mapA13;
                c2354Lad2.A01 = size;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2354Lad2;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            BuY buY3 = (BuY) next;
            UserKey userKey = buY3.A01;
            if (c2354Lad == null) {
                f = 1.0f;
                if (obj != null) {
                    c2477Lcl = new C2477Lcl(1.0f, f2, i2, false);
                } else {
                    if (!z && time - buY3.A00 < 10000) {
                        f = 0.1f;
                    }
                    c2477Lcl = new C2477Lcl(f, (i2 * 20) + 12, i2, false);
                }
            } else {
                java.util.Map map3 = c2354Lad.A04;
                if (map3 == null || (c2477Lcl2 = (C2477Lcl) map3.get(userKey)) == null) {
                    ImmutableList immutableList3 = c2354Lad.A02;
                    if (immutableList3 != null) {
                        for (Object obj3 : immutableList3) {
                            if (csz.areEqual(((BuY) obj3).A01, userKey)) {
                                obj = obj3;
                                break;
                            }
                        }
                    }
                    f = 1.0f;
                    if (obj != null) {
                        c2477Lcl = new C2477Lcl(1.0f, f2, i2, false);
                    } else {
                        if (!z) {
                            f = 0.1f;
                        }
                        c2477Lcl = new C2477Lcl(f, (i2 * 20) + 12, i2, false);
                    }
                } else {
                    c2477Lcl = new C2477Lcl(c2477Lcl2.A01, c2477Lcl2.A00, i2, c2477Lcl2.A03);
                }
            }
            mapA12.put(userKey, c2477Lcl);
            i2 = i3;
        }
    }

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        r30.A09(656857427, 0);
        try {
            ctM ctm = new ctM(7);
            Object[] objArr = 1OA.A00;
            2Vu r20 = ANR.A0U(r30, ctm, objArr);
            r30.A09(656857428, 0);
            2np r6 = Fv3.A0Q(r30, new ctM(8));
            r30.A09(656857429, 0);
            2Vu r22 = ANR.A0U(r30, new cwV(this, 89), objArr);
            Boolean bool = (Boolean) r20.getValue();
            boolean zBooleanValue = bool.booleanValue();
            C2354Lad c2354Lad = (C2354Lad) r22.getValue();
            r30.A09(656857430, 0);
            2Vw.A00(r30, new NMT(7, r20, c2354Lad, r22, this, r6, zBooleanValue), new Object[]{bool, this.A06, Integer.valueOf(this.A01)});
            20X r15 = Fv3.A0R(r30);
            long jA07 = 2J6.A07();
            1Rt r0 = 2H1.A0U(2H1.A0N(r15, 1S9.A06(jA07)), Fv5.A0l());
            long jA0G = 2J6.A0G();
            1Rt r18 = 2QR.A06(4bK.A02(r30.A0D, 2H1.A09(r0, jA0G), "seen_heads_container"), new cue(r6, 101), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            Iterator itA17 = 001.A17(c2354Lad.A04);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                UserKey userKey = (UserKey) entryA1A.getKey();
                C2477Lcl c2477Lcl = (C2477Lcl) entryA1A.getValue();
                if (c2477Lcl.A01 > 0.1f) {
                    arrayListA0z.add(new Bub(this.A08, 20Y.A0T(AbstractC1602L6v.A0c(20Y.A0K(20Y.A0E(2QL.A0B(2QL.A06(r15), Fv7.A0w(c2477Lcl.A00)), c2477Lcl.A01), Fv3.A04(c2477Lcl.A02)), jA07), new C0W(r30, this, 6)), this.A04, userKey));
                }
            }
            int i = c2354Lad.A01;
            if (i > 0) {
                int i2 = c2354Lad.A00;
                int i3 = (i2 * 20) + 12;
                int i4 = i2 + 1;
                FbUserSession fbUserSession = this.A08;
                Vtz vtz = this.A04;
                1Rt r2 = 20Y.A0K(2H1.A09(2QL.A0B(2QL.A06(r15), Fv7.A0x(i3)), jA0G), Fv3.A04(i4));
                csz.A0q(fbUserSession, 0);
                csz.A0q(vtz, 2);
                C2858Lji c2858Lji = new C2858Lji();
                c2858Lji.A01 = fbUserSession;
                c2858Lji.A00 = i;
                c2858Lji.A03 = vtz;
                c2858Lji.A02 = r2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2858Lji);
            }
            return new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
