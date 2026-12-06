package X;

import app.hushmessenger.extension.TonePalette;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEL implements NTJ {
    public static final Integer A00(abl ablVar) {
        if (ablVar == null) {
            return null;
        }
        switch (ablVar.ordinal()) {
            case TonePalette.NEUTRAL /* 1 */:
                return 0Rv.A00;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 0Rv.A01;
            case 3:
                return 0Rv.A0C;
            case 4:
                return 0Rv.A0N;
            case 5:
                return 0Rv.A0Y;
            case 6:
                return 0Rv.A0j;
            case 7:
                return 0Rv.A0u;
            case 8:
                return 0Rv.A15;
            case 9:
                return 0Rv.A1G;
            default:
                return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0123  */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2 A[SYNTHETIC] */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) throws 0S4 {
        LM3 lm3;
        String strA12;
        String str;
        Integer num;
        double dA03;
        JSONObject jSONObject;
        double dA04;
        double dA05;
        Integer numA00;
        ImmutableList immutableListA09;
        int iA0B;
        LMG lmg;
        String strA13;
        Integer numA01;
        String str2;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == 1121674727) {
            LMI lmi = new LMI(lm3.A00);
            JSONObject jSONObject2 = lmi.A01;
            if (!jSONObject2.isNull("location_name") && !jSONObject2.isNull("description")) {
                String strA14 = 4HW.A12(lmi.A0F("location_name"));
                if (strA14.length() > 0) {
                    String strA15 = 4HW.A12(lmi.A0F("description"));
                    if (strA15.length() > 0 && (strA12 = 4HW.A12(lmi.A0F("temperature_unit"))) != null) {
                        String strA16 = 4HW.A15(strA12);
                        int iHashCode = strA16.hashCode();
                        if (iHashCode != -137748906) {
                            if (iHashCode == 99) {
                                str2 = "c";
                            } else if (iHashCode == 102) {
                                str = "f";
                            } else if (iHashCode == 5555) {
                                str2 = "°c";
                            } else if (iHashCode == 5558) {
                                str = "°f";
                            } else if (iHashCode == 663366334) {
                                str2 = "celsius";
                            }
                            if (strA16.equals(str2)) {
                                num = 0Rv.A00;
                                dA03 = lmi.A03("temperature");
                                jSONObject = lmi.A00;
                                if (4HW.A1Z("temperature", jSONObject) && Math.abs(lmi.A03("temperature")) <= Double.MAX_VALUE) {
                                    dA04 = lmi.A03("daily_high");
                                    if (4HW.A1Z("daily_high", jSONObject) && Math.abs(lmi.A03("daily_high")) <= Double.MAX_VALUE) {
                                        dA05 = lmi.A03("daily_low");
                                        if (4HW.A1Z("daily_low", jSONObject) && Math.abs(lmi.A03("daily_low")) <= Double.MAX_VALUE) {
                                            Enum r11 = abl.A02;
                                            numA00 = A00(lmi.A0D("weather_icon", r11));
                                            if (numA00 != null && (immutableListA09 = lmi.A09("forecast", LMH.class)) != null && immutableListA09.size() >= 5) {
                                                List listA1S = QJb.A1S(immutableListA09, 5);
                                                ArrayList arrayListA02 = 39B.A02(listA1S);
                                                iA0B = 0;
                                                for (Object obj : listA1S) {
                                                    int i = iA0B + 1;
                                                    if (iA0B < 0) {
                                                        3Bc.A0L();
                                                        throw 0S4.createAndThrow();
                                                    }
                                                    lmg = new LMG(((L76) obj).A00);
                                                    if (!lmg.A01.isNull("label")) {
                                                        strA13 = 4HW.A12(lmg.A0F("label"));
                                                        if (strA13.length() > 0) {
                                                            double dA06 = lmg.A03("temperature");
                                                            if (!4HW.A1Z("temperature", lmg.A00) && Math.abs(dA06) <= Double.MAX_VALUE && (numA01 = A00(lmg.A0D("weather_icon", r11))) != null) {
                                                                String strA0D = 0SF.A0D(iA0B, ":", strA13);
                                                                MP5 mp5 = new MP5();
                                                                mp5.A02 = strA0D;
                                                                mp5.A03 = strA13;
                                                                mp5.A00 = dA06;
                                                                mp5.A01 = numA01;
                                                                iA0B = AbstractC1600L6t.A0B(mp5, arrayListA02, i);
                                                            }
                                                        }
                                                    }
                                                }
                                                NEZ nez = new NEZ();
                                                nez.A06 = strA14;
                                                nez.A05 = strA15;
                                                nez.A02 = dA03;
                                                nez.A00 = dA04;
                                                nez.A01 = dA05;
                                                nez.A04 = num;
                                                nez.A03 = numA00;
                                                nez.A07 = arrayListA02;
                                                nez.A08 = QJa.A00;
                                                return C5307Mm5.A03(nez);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            str = "fahrenheit";
                        }
                        if (strA16.equals(str)) {
                            num = 0Rv.A01;
                            dA03 = lmi.A03("temperature");
                            jSONObject = lmi.A00;
                            if (4HW.A1Z("temperature", jSONObject)) {
                                dA04 = lmi.A03("daily_high");
                                if (4HW.A1Z("daily_high", jSONObject)) {
                                    dA05 = lmi.A03("daily_low");
                                    if (4HW.A1Z("daily_low", jSONObject)) {
                                        Enum r12 = abl.A02;
                                        numA00 = A00(lmi.A0D("weather_icon", r12));
                                        if (numA00 != null) {
                                            List listA1S2 = QJb.A1S(immutableListA09, 5);
                                            ArrayList arrayListA03 = 39B.A02(listA1S2);
                                            iA0B = 0;
                                            while (r20.hasNext()) {
                                                int i2 = iA0B + 1;
                                                if (iA0B < 0) {
                                                    3Bc.A0L();
                                                    throw 0S4.createAndThrow();
                                                }
                                                lmg = new LMG(((L76) obj).A00);
                                                if (!lmg.A01.isNull("label")) {
                                                    strA13 = 4HW.A12(lmg.A0F("label"));
                                                    if (strA13.length() > 0) {
                                                        double dA07 = lmg.A03("temperature");
                                                        if (!4HW.A1Z("temperature", lmg.A00)) {
                                                        }
                                                    }
                                                }
                                            }
                                            NEZ nez2 = new NEZ();
                                            nez2.A06 = strA14;
                                            nez2.A05 = strA15;
                                            nez2.A02 = dA03;
                                            nez2.A00 = dA04;
                                            nez2.A01 = dA05;
                                            nez2.A04 = num;
                                            nez2.A03 = numA00;
                                            nez2.A07 = arrayListA03;
                                            nez2.A08 = QJa.A00;
                                            return C5307Mm5.A03(nez2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof NEZ) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof NEZ) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
