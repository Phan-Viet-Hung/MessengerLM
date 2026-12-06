package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY2 implements 655 {
    public final int $t;
    public final int A00;
    public final Object A01;

    public KY2(Object obj, int i, int i2) {
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    public void Edf(Throwable th) {
        String str;
        String str2;
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                J0p j0p = (J0p) this.A01;
                int i = this.A00;
                if (J0p.A06(j0p, i)) {
                    0sS.A0I("OpenMsysSharedMedia", "Failed to request the next Open shared-media page", th);
                    J0p.A04(j0p, "Failed to request the next Open shared-media page", i);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(th);
                str = "M4MontagePreferenceFragment";
                str2 = "error fetching stories_data_audience_mode_list";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(th);
                str = "M4MontagePreferenceFragment";
                str2 = "error fetching montage all settings";
                break;
            default:
                csz.A0q(th, 0);
                0sS.A0I("ThreadDetailsOpenFirstPage", "Failed to read the first page", th);
                HtQ.A00(JEW.A05, (HtQ) this.A01, (List) null, this.A00, true, false);
                return;
        }
        0sS.A0H(str, str2, th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:97:0x0181  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws 0S4 {
        InterfaceC1170Kvp interfaceC1170Kvp;
        InterfaceC1169Kvo interfaceC1169KvoDUw;
        InterfaceC1540L4h interfaceC1540L4hDNj;
        String strB34;
        InterfaceC1537L4e interfaceC1537L4eDUp;
        InterfaceC1161Kvg interfaceC1161KvgDNe;
        ImmutableList immutableListB35;
        InterfaceC1537L4e interfaceC1537L4eDUp2;
        int i;
        int i2;
        JG0 jg0B80;
        1Bu r0;
        InterfaceC1537L4e interfaceC1537L4eDUp3;
        InterfaceC1161Kvg interfaceC1161KvgDNe2;
        InterfaceC1537L4e interfaceC1537L4eDUp4;
        boolean z;
        ImmutableList immutableListOf;
        switch (this.$t) {
            case 0:
                boolean zA1V = 001.A1V(obj);
                J0p j0p = (J0p) this.A01;
                int i3 = this.A00;
                synchronized (j0p) {
                    if (J0p.A07(j0p, i3)) {
                        z = true;
                        if (!zA1V) {
                            j0p.A0B = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    break;
                }
                if (z) {
                    SharedMediaDataModel sharedMediaDataModel = (SharedMediaDataModel) j0p.getValue();
                    if (sharedMediaDataModel == null || (immutableListOf = sharedMediaDataModel.A00) == null) {
                        immutableListOf = ImmutableList.of();
                    }
                    J0p.A02(j0p, immutableListOf, (String) null, i3);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                63B r2 = (63B) obj;
                if (r2 != null) {
                    InterfaceC1162Kvh interfaceC1162Kvh = (InterfaceC1162Kvh) r2.Cue();
                    String string = null;
                    L60 l60D8k = (interfaceC1162Kvh == null || (interfaceC1537L4eDUp4 = interfaceC1162Kvh.DUp()) == null) ? null : interfaceC1537L4eDUp4.D8k();
                    J3W j3w = (J3W) this.A01;
                    J3W.A01(j3w, (interfaceC1162Kvh == null || (interfaceC1537L4eDUp3 = interfaceC1162Kvh.DUp()) == null || (interfaceC1161KvgDNe2 = interfaceC1537L4eDUp3.DNe()) == null) ? null : interfaceC1161KvgDNe2.B34(), this.A00);
                    b96 b96Var = (b96) 19I.A0F(j3w.A0N);
                    boolean z2 = true;
                    if (b96Var != null) {
                        String str = j3w.A07;
                        if (str == null) {
                            r0 = 1Bu.A05;
                        } else {
                            try {
                                r0 = 1Bu.valueOf(str);
                            } catch (IllegalArgumentException unused) {
                                r0 = 1Bu.A05;
                            }
                        }
                        if (!b96Var.A02(r0)) {
                            if (interfaceC1162Kvh != null) {
                                strB34 = null;
                            } else {
                                strB34 = null;
                            }
                            j3w.A07 = strB34;
                        }
                        break;
                    } else {
                        if (interfaceC1162Kvh != null || (interfaceC1537L4eDUp = interfaceC1162Kvh.DUp()) == null || (interfaceC1161KvgDNe = interfaceC1537L4eDUp.DNe()) == null) {
                            strB34 = null;
                        } else {
                            strB34 = interfaceC1161KvgDNe.B34();
                        }
                        j3w.A07 = strB34;
                    }
                    j3w.A0A = l60D8k != null ? l60D8k.CaO() : null;
                    U9T u9tAtb = l60D8k != null ? l60D8k.Atb() : null;
                    j3w.A01 = u9tAtb;
                    Context context = j3w.getContext();
                    if (u9tAtb != null && context != null) {
                        19I.A0H(j3w.A0U);
                        boolean zA00 = Jxt.A00(u9tAtb, j3w.A0A);
                        j3w.A0F = zA00;
                        if (zA00) {
                            InterfaceC1160Kvf interfaceC1160KvfCaP = l60D8k.CaP();
                            if (interfaceC1160KvfCaP != null && (jg0B80 = interfaceC1160KvfCaP.B80()) != null) {
                                string = jg0B80.toString();
                            }
                            String strCaN = l60D8k.CaN();
                            0MK r9 = HqA.A09(j3w.A0K);
                            String strA00 = Jzo.A00(context, u9tAtb);
                            if (7Bs.A1V(JG0.A02, string)) {
                                i = 2132031522;
                            } else {
                                boolean zA1V2 = 7Bs.A1V(JG0.A03, string);
                                i = 2132031517;
                                if (zA1V2) {
                                    i = 2132031518;
                                }
                            }
                            CharSequence charSequenceA01 = ((Jzo) r9.get()).A01(context, u9tAtb, context.getString(i), strCaN);
                            r9.get();
                            int iOrdinal = u9tAtb.ordinal();
                            String string2 = null;
                            if (iOrdinal != 10) {
                                if (iOrdinal != 11) {
                                    i2 = (iOrdinal == 12 || iOrdinal == 8) ? 2132026475 : 2132026478;
                                }
                                string2 = context.getString(i2);
                            }
                            if (strA00 != null && strA00.length() != 0 && charSequenceA01 != null && charSequenceA01.length() != 0) {
                                r9.get();
                                int i4 = iOrdinal == 10 ? 2132542695 : 2132542696;
                                KAv kAvA00 = KAv.A00(u9tAtb, j3w, 41);
                                Ins ins = new Ins();
                                ins.A00 = i4;
                                ins.A04 = strA00;
                                ins.A02 = charSequenceA01;
                                ins.A03 = string2;
                                ins.A01 = kAvA00;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                j3w.A04 = ins;
                                Uuz uuz = (Uuz) 19I.A0F(j3w.A0T);
                                FbUserSession fbUserSession = j3w.A02;
                                if (fbUserSession == null) {
                                    18k.A1I();
                                    throw 0S4.createAndThrow();
                                }
                                uuz.A05(u9tAtb, fbUserSession, "STORY_PRIVACY", "");
                            }
                        } else {
                            j3w.A04 = null;
                        }
                        j3w.A1q();
                        j3w.A1s();
                    }
                    if (l60D8k != null && (immutableListB35 = l60D8k.B35()) != null) {
                        if (interfaceC1162Kvh == null || (interfaceC1537L4eDUp2 = interfaceC1162Kvh.DUp()) == null || interfaceC1537L4eDUp2.E7i()) {
                            z2 = false;
                        } else {
                            int size = immutableListB35.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size) {
                                    z2 = false;
                                } else {
                                    String strDNX = ((InterfaceC1159Kve) immutableListB35.get(i5)).DNX();
                                    if (strDNX == null || !"PUBLIC".equals(strDNX)) {
                                        i5++;
                                    }
                                }
                            }
                        }
                        JzI jzI = (JzI) 19I.A0F(j3w.A0L);
                        Object obj2 = 190.A01(134).get();
                        csz.A0a(obj2);
                        String str2 = ((User) obj2).A18;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String strValueOf = String.valueOf(19I.A00(jzI.A00));
                        String strValueOf2 = String.valueOf(z2);
                        5jn r3 = 19I.A0B(jzI.A03);
                        r3.FOy(JzI.A04, 0SF.A15(str2, ":", strValueOf, ":", strValueOf2));
                        r3.commit();
                        if (j3w.isAdded()) {
                            j3w.A0E = z2;
                            j3w.A1q();
                        }
                    }
                    Uuz uuz2 = (Uuz) 19I.A0F(j3w.A0T);
                    FbUserSession fbUserSession2 = j3w.A02;
                    if (fbUserSession2 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    uuz2.A03(j3w.A01, fbUserSession2, "STORY_PRIVACY");
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                63B r4 = (63B) obj;
                if (r4 == null || (interfaceC1170Kvp = (InterfaceC1170Kvp) r4.Cue()) == null || (interfaceC1169KvoDUw = interfaceC1170Kvp.DUw()) == null || (interfaceC1540L4hDNj = interfaceC1169KvoDUw.DNj()) == null) {
                    return;
                }
                J3W j3w2 = (J3W) this.A01;
                J3W.A01(j3w2, interfaceC1540L4hDNj.B34(), this.A00);
                if (j3w2.A07 == null) {
                    j3w2.A07 = interfaceC1540L4hDNj.B34();
                    InterfaceC1168Kvn interfaceC1168KvnBSX = interfaceC1540L4hDNj.BSX();
                    j3w2.A00 = interfaceC1168KvnBSX != null ? interfaceC1168KvnBSX.getCount() : 0;
                }
                boolean z3 = !interfaceC1540L4hDNj.E1K();
                j3w2.A0C = z3;
                if (j3w2.A05 == null) {
                    j3w2.A05 = Boolean.valueOf(z3);
                }
                j3w2.A1s();
                j3w2.A1q();
                return;
            default:
                List list = (List) obj;
                HtQ.A00(list == null ? JEW.A07 : JEW.A04, (HtQ) this.A01, list, this.A00, true, false);
                return;
        }
    }
}
