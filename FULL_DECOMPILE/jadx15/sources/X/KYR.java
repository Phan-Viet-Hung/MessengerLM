package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYR implements 655 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ HtJ A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public KYR(HtJ htJ, List list, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A02 = htJ;
        this.A08 = z;
        this.A00 = i;
        this.A05 = z2;
        this.A06 = z3;
        this.A01 = i2;
        this.A03 = list;
        this.A04 = z4;
        this.A07 = z5;
    }

    public void Edf(Throwable th) {
        SX9 hqb;
        csz.A0n(th);
        boolean z = this.A07;
        HtJ htJ = this.A02;
        int i = this.A00;
        if (z) {
            hqb = new SX9(th, htJ, i, 1, this.A06, this.A05);
        } else {
            hqb = new Hqb(i, 7, th, htJ);
        }
        htJ.A00.post(new RunnableC0376Kbx(htJ, hqb, i));
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:98:0x0220  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ArrayList arrayListA10;
        02y r0;
        Integer num;
        Integer numA01;
        Long nullableLong;
        AwB awB;
        B1h b1hAO8;
        final Gl2 gl2 = (Gl2) obj;
        HtJ htJ = this.A02;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = this.A08;
        if (z) {
            htJ.A0q = 4HX.A0v(Integer.valueOf(this.A00), gl2 != null ? 18k.A04(gl2) : 0);
        }
        boolean z2 = this.A05;
        boolean z3 = this.A06;
        boolean z4 = htJ.A0v;
        int i = this.A01;
        boolean z5 = z ? false : true;
        List listA01 = K2t.A01(gl2, i, jCurrentTimeMillis, z2, z3, z4, z5, z5);
        JuL juL = (JuL) 19I.A0F(htJ.A0K);
        FbUserSession fbUserSession = htJ.A04;
        List listA02 = juL.A02(fbUserSession, listA01);
        if (z) {
            arrayListA10 = QJa.A00;
        } else {
            boolean z6 = htJ.A0v;
            List<IpH> list = this.A03;
            csz.A0q(list, 6);
            if (gl2 == null || i <= 0) {
                arrayListA10 = QJa.A00;
            } else {
                ArrayList arrayListA11 = 001.A10(18k.A04(gl2) + list.size());
                HashSet hashSet = new HashSet(i);
                for (IpH ipH : list) {
                    String str = ipH.A05;
                    Long l = ipH.A02;
                    csz.A0n(str);
                    JP5 jp5 = new JP5();
                    jp5.A02 = str;
                    jp5.A01 = l;
                    jp5.A00 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA11.add(jp5);
                }
                int iA04 = 18k.A04(gl2);
                for (final int i2 = 0; i2 < iA04; i2++) {
                    IpX ipXA00 = K2t.A00(gl2, i2, true, z6);
                    if (ipXA00 != null) {
                        K5m k5m = K5m.A00;
                        if (!ipXA00.A0J && !ipXA00.A0K && !ipXA00.A0N && !ipXA00.A0M) {
                            Integer num2 = ipXA00.A04;
                            if (num2 != null && num2.intValue() == 3006 && ((num = ipXA00.A03) == null || (num.intValue() != 3025 && ipXA00.A0L && K5m.A00(K5m.A04(ipXA00, jCurrentTimeMillis, true), jCurrentTimeMillis, false) == null))) {
                                Integer num3 = ipXA00.A02;
                                if (num3 != null) {
                                    numA01 = K5m.A01(num3);
                                } else {
                                    Integer num4 = ipXA00.A03;
                                    if (num4 == null || num4.intValue() != 2009) {
                                        numA01 = 0Rv.A00;
                                        if (!ipXA00.A0I) {
                                            numA01 = null;
                                        }
                                    } else {
                                        numA01 = 0Rv.A01;
                                    }
                                }
                                if (numA01 != 0Rv.A00 || z2) {
                                    if (numA01 == 0Rv.A01) {
                                        if (z3) {
                                            nullableLong = ((6BW) gl2).resultSet.getNullableLong(i2, 190);
                                            if (nullableLong != null) {
                                                long jLongValue = nullableLong.longValue();
                                                if (hashSet.add(nullableLong)) {
                                                    try {
                                                        awB = (AwB) gl2.A01.getNullableAdaptedObject(i2, new Function0() { // from class: X.KdL
                                                            public final Object invoke() {
                                                                Gl2 gl3 = gl2;
                                                                return ((6BW) gl3).resultSet.getString(i2, 189);
                                                            }
                                                        });
                                                        if (awB == null) {
                                                            b1hAO8 = awB.AO8();
                                                            if (b1hAO8 != null || b1hAO8.A05(B1i.class, "fetch_params") == null) {
                                                                0sS.A0F("FacebookSharedContentPreviewRowAdapter", "Skipping pending Receiver Fetch row without fetch params");
                                                            } else {
                                                                String strA0W = ipXA00.A0G;
                                                                if (strA0W == null) {
                                                                    strA0W = 0SF.A0W("xma:", jLongValue);
                                                                }
                                                                String strValueOf = String.valueOf(((6BW) gl2).resultSet.getLong(i2, 6));
                                                                Ioj ioj = new Ioj();
                                                                ioj.A00 = jLongValue;
                                                                ioj.A02 = strValueOf;
                                                                ioj.A01 = awB;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                r0 = 02y.A00(strA0W, ioj);
                                                                String str2 = (String) r0.first;
                                                                Ioj ioj2 = (Ioj) r0.second;
                                                                Long l2 = ipXA00.A05;
                                                                csz.A0q(str2, 0);
                                                                JP5 jp6 = new JP5();
                                                                jp6.A02 = str2;
                                                                jp6.A01 = l2;
                                                                jp6.A00 = ioj2;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                arrayListA11.add(jp6);
                                                            }
                                                        }
                                                    } catch (JSONException e) {
                                                        0sS.A0I("FacebookSharedContentPreviewRowAdapter", "Malformed XMA content ref", e);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (numA01 != null) {
                                        nullableLong = ((6BW) gl2).resultSet.getNullableLong(i2, 190);
                                        if (nullableLong != null) {
                                            long jLongValue2 = nullableLong.longValue();
                                            if (hashSet.add(nullableLong)) {
                                                awB = (AwB) gl2.A01.getNullableAdaptedObject(i2, new Function0() { // from class: X.KdL
                                                    public final Object invoke() {
                                                        Gl2 gl3 = gl2;
                                                        return ((6BW) gl3).resultSet.getString(i2, 189);
                                                    }
                                                });
                                                if (awB == null) {
                                                    b1hAO8 = awB.AO8();
                                                    if (b1hAO8 != null) {
                                                    }
                                                    0sS.A0F("FacebookSharedContentPreviewRowAdapter", "Skipping pending Receiver Fetch row without fetch params");
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                IpH ipHA05 = k5m.A05(ipXA00, jCurrentTimeMillis, z2, z3, true, true);
                                if (ipHA05 != null) {
                                    r0 = 02y.A00(ipHA05.A05, (Object) null);
                                    String str3 = (String) r0.first;
                                    Ioj ioj3 = (Ioj) r0.second;
                                    Long l3 = ipXA00.A05;
                                    csz.A0q(str3, 0);
                                    JP5 jp7 = new JP5();
                                    jp7.A02 = str3;
                                    jp7.A01 = l3;
                                    jp7.A00 = ioj3;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA11.add(jp7);
                                }
                            }
                        }
                    }
                }
                List listA1V = QJb.A1V(QJb.A1a(arrayListA11), new Ng0(HqP.A01(139), 19));
                arrayListA10 = 001.A10(i);
                HashSet hashSet2 = new HashSet(i);
                Iterator it = listA1V.iterator();
                while (it.hasNext()) {
                    JP5 jp8 = (JP5) ((1xS) it.next()).A01;
                    if (hashSet2.add(jp8.A02)) {
                        Ioj ioj4 = jp8.A00;
                        if (ioj4 != null) {
                            arrayListA10.add(ioj4);
                        }
                        if (hashSet2.size() == i) {
                            break;
                        }
                    }
                }
            }
        }
        cwA cwa = (!arrayListA10.isEmpty() && this.A04 && htJ.A0O.A03(this.A00) && ((98t) 19I.A0F(htJ.A0L)).A00() && 18k.A1Y(1B2.A09(), 36316873360682367L)) ? (cwA) htJ.A0Z.invoke(fbUserSession) : null;
        int i3 = this.A00;
        htJ.A00.post(new RunnableC0376Kbx(htJ, new KlC(cwa, htJ, listA02, arrayListA10, i3, z, this.A07, z2, z3), i3));
    }
}
