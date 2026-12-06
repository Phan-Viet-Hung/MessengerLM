package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.M1a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC3868M1a extends T2J {
    /* JADX WARN: Code duplicated, block: B:73:0x0157  */
    public void A00(View view, MotionEvent motionEvent) {
        5wd r0;
        Object value;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String string;
        String string2;
        String strA00;
        if (this instanceof MAF) {
            MAF maf = (MAF) this;
            if (motionEvent.getAction() != 1 || motionEvent.getEventTime() - motionEvent.getDownTime() >= ViewConfiguration.getLongPressTimeout()) {
                return;
            }
            FoaLinkLauncher.A00.A00(maf.A01, maf.A02, 0Rv.A0Y, 0Rv.A01, maf.A03.A00);
            return;
        }
        MAG mag = (MAG) this;
        if (motionEvent.getAction() == 1) {
            M7U m7u = mag.A00;
            C4444MPt c4444MPt = m7u.A00;
            boolean z7 = c4444MPt.A04.size() > 1;
            C4831McN c4831McN = (C4831McN) QJb.A0y(c4444MPt.A04);
            if (c4831McN != null) {
                boolean zA1W = 001.A1W(c4831McN.A01, 0Rv.A0N);
                AoM aoMA00 = AoL.A00(0Rv.A0K);
                aoMA00.A04(MGM.CitationSource, zA1W ? "3p" : "1p");
                aoMA00.A04(MGM.CitationReference, String.valueOf(c4444MPt.A00));
                aoMA00.A04(MGM.CitationTye, z7 ? "grouped" : "single");
                aoMA00.A03();
            }
            C4444MPt c4444MPt2 = m7u.A00;
            String str = c4444MPt2.A01;
            if (str != null && str.length() != 0) {
                if (c4444MPt2.A04.size() <= 1) {
                    RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler = mag.A01;
                    if (richResponseCitationInlineEntitySpanHandler.A0C != MGN.A02) {
                        if (!(!RichResponseCitationInlineEntitySpanHandler.A05(m7u))) {
                            C5219Mjx.A00.A01(richResponseCitationInlineEntitySpanHandler.A04, richResponseCitationInlineEntitySpanHandler.A06, 0Rv.A0Y, c4444MPt2.A03, richResponseCitationInlineEntitySpanHandler.A0B);
                            return;
                        }
                    }
                }
                Context contextA08 = 18l.A08(view);
                RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler2 = mag.A01;
                MGN mgn = richResponseCitationInlineEntitySpanHandler2.A0C;
                MGN mgn2 = MGN.A02;
                InterfaceC6707NSb interfaceC6707NSb = richResponseCitationInlineEntitySpanHandler2.A06;
                List<C4831McN> list = m7u.A00.A04;
                ArrayList arrayListA02 = 39B.A02(list);
                for (C4831McN c4831McN2 : list) {
                    String str2 = c4831McN2.A05;
                    if (str2 == null) {
                        str2 = null;
                    } else if (str2.length() == 0) {
                        str2 = c4831McN2.A02;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = c4831McN2.A02;
                    Uri uri = c4831McN2.A00;
                    if (uri == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    C5152Mhr c5152Mhr = c4831McN2.A06;
                    if (c5152Mhr == null || (strA00 = C5152Mhr.A00(c5152Mhr)) == null) {
                        string2 = null;
                    } else {
                        try {
                            Uri uriA04 = 09E.A04(strA00);
                            if (uriA04 != null) {
                                string2 = uriA04.toString();
                            } else {
                                string2 = null;
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    arrayListA02.add(new C4825McH(str2, string, null, str3, string2, c4831McN2.A03, null, null));
                }
                1Y8.A0C();
                if (mgn == mgn2) {
                    z = false;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                    z6 = true;
                } else {
                    z = true;
                    z2 = false;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                }
                C5167Mi6 c5167Mi6 = new C5167Mi6(false, false, true, true, z, true, true, z2, true, false, true, true, false, z3, z4, false, z5, z6);
                Hq8 hq8 = richResponseCitationInlineEntitySpanHandler2.A07;
                C4713MaP c4713MaP = new C4713MaP();
                c4713MaP.A00 = 0Rv.A0K;
                AbstractC5260Mkm.A03(contextA08, richResponseCitationInlineEntitySpanHandler2.A05, interfaceC6707NSb, c4713MaP, hq8, c5167Mi6, arrayListA02, null, richResponseCitationInlineEntitySpanHandler2.A09, C6615NOm.A04(contextA08, richResponseCitationInlineEntitySpanHandler2, 45));
                return;
            }
            RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler3 = mag.A01;
            Iterator itA0i = Fv9.A0i(InterfaceC7029Nby.class, richResponseCitationInlineEntitySpanHandler3.A0B);
            do {
                if (!itA0i.hasNext()) {
                    return;
                }
                java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                r0 = Fv3.A15(entryA1A);
                value = entryA1A.getValue();
            } while (!Fv4.A1b(InterfaceC7029Nby.class, r0));
            InterfaceC7029Nby interfaceC7029Nby = (InterfaceC7029Nby) (value instanceof InterfaceC7029Nby ? value : null);
            if (interfaceC7029Nby != null) {
                interfaceC7029Nby.Ej9(view, richResponseCitationInlineEntitySpanHandler3.A06, m7u, motionEvent.getRawX(), motionEvent.getRawY());
            }
        }
    }

    public final void onClick(View view) {
    }
}
