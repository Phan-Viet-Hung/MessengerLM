package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX9 implements Function {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ Jjm A04;

    public KX9(FbUserSession fbUserSession, Jjm jjm, long j, long j2, long j3) {
        this.A04 = jjm;
        this.A03 = fbUserSession;
        this.A02 = j;
        this.A00 = j2;
        this.A01 = j3;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x011c A[EDGE_INSN: B:139:0x011c->B:57:0x011c BREAK  A[LOOP:2: B:46:0x0100->B:140:0x0100], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object objCue;
        InterfaceC0949KsG interfaceC0949KsGCtv;
        InterfaceC0947KsE interfaceC0947KsEAus;
        int length;
        int i;
        boolean z;
        JoV joV;
        String str;
        boolean zEquals;
        int i2;
        int i3;
        boolean zA1J;
        63B r19 = (63B) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        19I.A0H(this.A04.A00);
        FbUserSession fbUserSession = this.A03;
        long j = jCurrentTimeMillis - this.A02;
        0K2 r4 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2574));
        if (r4.isSampled()) {
            18k.A1M(r4, "biim__suggested__reply");
            Hxv hxv = new Hxv();
            hxv.A06(7Bq.A00(124), Long.valueOf(j));
            18o.A0I(r4, hxv, fbUserSession);
        }
        if (r19 != null && (objCue = r19.Cue()) != null) {
            InterfaceC0951KsI interfaceC0951KsI = (InterfaceC0951KsI) objCue;
            if (!interfaceC0951KsI.B8o().isEmpty()) {
                ImmutableList<InterfaceC0950KsH> immutableListB8o = interfaceC0951KsI.B8o();
                ArrayList arrayListA10 = 001.A10(immutableListB8o.size());
                for (InterfaceC0950KsH interfaceC0950KsH : immutableListB8o) {
                    if (interfaceC0950KsH != null && (interfaceC0949KsGCtv = interfaceC0950KsH.Ctv()) != null && interfaceC0949KsGCtv.AGb() != null) {
                        InterfaceC0949KsG interfaceC0949KsGCtv2 = interfaceC0950KsH.Ctv();
                        csz.A0p(interfaceC0949KsGCtv2);
                        InterfaceC0948KsF interfaceC0948KsFAGb = interfaceC0949KsGCtv2.AGb();
                        if (interfaceC0948KsFAGb != null && (interfaceC0947KsEAus = interfaceC0948KsFAGb.Aus()) != null && interfaceC0947KsEAus.BgF() != null) {
                            InterfaceC0947KsE interfaceC0947KsEAus2 = interfaceC0948KsFAGb.Aus();
                            csz.A0p(interfaceC0947KsEAus2);
                            InterfaceC0946KsD interfaceC0946KsDBgF = interfaceC0947KsEAus2.BgF();
                            csz.A0p(interfaceC0946KsDBgF);
                            if (interfaceC0946KsDBgF.AGZ() != null) {
                                InterfaceC0947KsE interfaceC0947KsEAus3 = interfaceC0948KsFAGb.Aus();
                                csz.A0p(interfaceC0947KsEAus3);
                                InterfaceC0946KsD interfaceC0946KsDBgF2 = interfaceC0947KsEAus3.BgF();
                                csz.A0p(interfaceC0946KsDBgF2);
                                L4P l4pAGZ = interfaceC0946KsDBgF2.AGZ();
                                if (l4pAGZ != null) {
                                    String strDC0 = l4pAGZ.DC0();
                                    String strDC1 = l4pAGZ.DC1();
                                    String strDC6 = l4pAGZ.DC6();
                                    if (strDC1 != null) {
                                        int length2 = strDC1.length() - 1;
                                        int i4 = 0;
                                        boolean z2 = false;
                                        while (i4 <= length2) {
                                            int i5 = length2;
                                            if (!z2) {
                                                i5 = i4;
                                            }
                                            boolean zA1J2 = 18m.A1J(strDC1.charAt(i5), 32);
                                            if (z2) {
                                                if (!zA1J2) {
                                                    break;
                                                }
                                                length2--;
                                            } else if (zA1J2) {
                                                i4++;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                        if (18n.A0S(length2, i4, strDC1).length() != 0) {
                                            joV = new JoV();
                                            joV.A06 = strDC1;
                                            joV.A01 = JEC.A02;
                                            joV.A00 = 2132038846;
                                        } else if (strDC0 != null) {
                                            length = strDC0.length() - 1;
                                            i = 0;
                                            z = false;
                                            while (i <= length) {
                                                i3 = length;
                                                if (!z) {
                                                    i3 = i;
                                                }
                                                zA1J = 18m.A1J(strDC0.charAt(i3), 32);
                                                if (!z) {
                                                    if (zA1J) {
                                                        break;
                                                    }
                                                    length--;
                                                } else if (zA1J) {
                                                    i++;
                                                } else {
                                                    z = true;
                                                }
                                            }
                                            if (18n.A0S(length, i, strDC0).length() == 0 && strDC6 != null) {
                                                int length3 = strDC6.length() - 1;
                                                int i6 = 0;
                                                boolean z3 = false;
                                                while (i6 <= length3) {
                                                    int i7 = length3;
                                                    if (!z3) {
                                                        i7 = i6;
                                                    }
                                                    boolean zA1J3 = 18m.A1J(strDC6.charAt(i7), 32);
                                                    if (z3) {
                                                        if (!zA1J3) {
                                                            break;
                                                        }
                                                        length3--;
                                                    } else if (zA1J3) {
                                                        i6++;
                                                    } else {
                                                        z3 = true;
                                                    }
                                                }
                                                if (18n.A0S(length3, i6, strDC6).length() != 0) {
                                                    joV = new JoV();
                                                    joV.A06 = strDC0;
                                                    joV.A01 = JEC.A05;
                                                    joV.A09 = strDC6;
                                                    int iHashCode = strDC6.hashCode();
                                                    if (iHashCode != -1611296843) {
                                                        if (iHashCode != 517424258) {
                                                            if (iHashCode == 719927989) {
                                                                zEquals = strDC6.equals("USER_FAQ_SAVED_REPLY");
                                                                i2 = 2132038847;
                                                                if (!zEquals) {
                                                                }
                                                            }
                                                            joV.A00 = i2;
                                                        } else {
                                                            str = "USER_FAQ";
                                                        }
                                                        i2 = 0;
                                                        joV.A00 = i2;
                                                    } else {
                                                        str = "LOCATION";
                                                    }
                                                    zEquals = strDC6.equals(str);
                                                    i2 = 2132038845;
                                                    if (!zEquals) {
                                                        i2 = 0;
                                                    }
                                                    joV.A00 = i2;
                                                }
                                            }
                                        }
                                        arrayListA10.add(new ReplyEntry(joV));
                                    } else if (strDC0 != null) {
                                        length = strDC0.length() - 1;
                                        i = 0;
                                        z = false;
                                        while (i <= length) {
                                            i3 = length;
                                            if (!z) {
                                                i3 = i;
                                            }
                                            zA1J = 18m.A1J(strDC0.charAt(i3), 32);
                                            if (!z) {
                                                if (zA1J) {
                                                    break;
                                                    break;
                                                }
                                                length--;
                                            } else if (zA1J) {
                                                z = true;
                                            } else {
                                                i++;
                                            }
                                        }
                                        if (18n.A0S(length, i, strDC0).length() == 0) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!arrayListA10.isEmpty()) {
                    ImmutableList.of();
                    return new SuggestedReplyOpenTopSheetParams(ImmutableList.copyOf(arrayListA10), (String) null, this.A01, this.A00, true);
                }
            }
        }
        return null;
    }
}
