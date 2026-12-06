package X;

import android.content.ContentUris;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5206Mji {
    public static final C5206Mji A00 = new C5206Mji();
    public static final 19A A01 = Dhg.A0x("^[0-9]+$");
    public static final 19A A02 = Dhg.A0x("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    public static final List A00(Context context, InterfaceC6707NSb interfaceC6707NSb, List list) {
        C4379MNg c4379MNg;
        String strA03;
        Long lA1S;
        csz.A0f(list);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC6732NTa interfaceC6732NTa = (InterfaceC6732NTa) it.next();
            if (interfaceC6732NTa instanceof N6F) {
                N6F n6f = (N6F) interfaceC6732NTa;
                csz.A0n(n6f);
                c4379MNg = new C4379MNg();
                c4379MNg.A01 = n6f;
                c4379MNg.A00 = null;
            } else if (interfaceC6732NTa instanceof C6173N5d) {
                C6173N5d c6173N5d = (C6173N5d) interfaceC6732NTa;
                csz.A0f(c6173N5d);
                Iterator itA14 = AbstractC1601L6u.A14(411);
                do {
                    if (!itA14.hasNext()) {
                        strA03 = null;
                        break;
                    }
                    strA03 = ((1MX) ((MXE) itA14.next()).A00.DRE()).A03((FbUserSession) interfaceC6707NSb, 1Os.A0r);
                } while (strA03 == null);
                if ("IMAGE".equals(c6173N5d.A03)) {
                    String str = c6173N5d.A02;
                    if (A01.A0A(str) && (lA1S = Skh.A1S(str)) != null) {
                        long jLongValue = lA1S.longValue();
                        if (jLongValue > 0 && strA03 != null && strA03.length() != 0) {
                            19A r6 = A02;
                            if (r6.A0A(strA03)) {
                                String str2 = c6173N5d.A01;
                                if (r6.A0A(str2) && str2.equalsIgnoreCase(strA03)) {
                                    int i = Build.VERSION.SDK_INT;
                                    String strA00 = 7Bq.A00(3);
                                    if (i >= 34) {
                                        if (07q.A00(context, strA00) != 0) {
                                            strA00 = 4HV.A00(3);
                                        }
                                        C5152Mhr c5152Mhr = new C5152Mhr(18k.A0w(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, jLongValue)), null, "image/*", null, null, 1.0f, 1.0f, Long.MAX_VALUE);
                                        N6F n6f2 = new N6F(null, null, null, null, null, null, c5152Mhr, c5152Mhr, null, null, null);
                                        C4380MNh c4380MNh = c6173N5d.A00;
                                        c4379MNg = new C4379MNg();
                                        c4379MNg.A01 = n6f2;
                                        c4379MNg.A00 = c4380MNh;
                                    } else if (i < 33) {
                                        strA00 = 000.A00(2);
                                    }
                                    if (07q.A00(context, strA00) == 0) {
                                        C5152Mhr c5152Mhr2 = new C5152Mhr(18k.A0w(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, jLongValue)), null, "image/*", null, null, 1.0f, 1.0f, Long.MAX_VALUE);
                                        N6F n6f3 = new N6F(null, null, null, null, null, null, c5152Mhr2, c5152Mhr2, null, null, null);
                                        C4380MNh c4380MNh2 = c6173N5d.A00;
                                        c4379MNg = new C4379MNg();
                                        c4379MNg.A01 = n6f3;
                                        c4379MNg.A00 = c4380MNh2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c4379MNg);
        }
        return arrayListA0z;
    }
}
