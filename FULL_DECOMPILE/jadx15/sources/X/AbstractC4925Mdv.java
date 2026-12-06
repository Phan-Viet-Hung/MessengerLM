package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mdv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4925Mdv {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 5Dq A00(MCS mcs) throws 0Up {
        2QF r0;
        switch (mcs.ordinal()) {
            case 0:
            case 22:
                r0 = 2QF.A0B;
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r0 = 2QF.A0D;
                break;
            case 3:
                r0 = 2QF.A07;
                break;
            case 4:
                r0 = 2HT.A09;
                break;
            case 5:
                r0 = 2QF.A08;
                break;
            case 6:
            case 9:
            case 18:
                r0 = 2QF.A0I;
                break;
            case 7:
                r0 = 2QF.A0F;
                break;
            case 8:
                r0 = 2QF.A0A;
                break;
            case 10:
                r0 = 1gz.A0H;
                break;
            case 11:
                r0 = 1gz.A04;
                break;
            case 12:
                r0 = 1gz.A0I;
                break;
            case 13:
                r0 = 1gz.A0G;
                break;
            case 14:
                r0 = 2HT.A0J;
                break;
            case 15:
                r0 = 2HT.A0K;
                break;
            case 16:
            case 20:
                r0 = 2QF.A09;
                break;
            case 17:
                r0 = 2BO.A08;
                break;
            case 19:
                r0 = 2BO.A07;
                break;
            case 21:
                r0 = 2BO.A0B;
                break;
            case 23:
            case 24:
                r0 = 1gz.A0A;
                break;
            default:
                throw 18k.A1A();
        }
        return (5Dq) r0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 20V A01(Integer num) throws 0Up {
        switch (num.intValue()) {
            case 0:
                return 20V.A07;
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
                return 20V.A02;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 6:
            case 11:
                return 20V.A03;
            case 3:
                return 20V.A08;
            case 5:
            case 14:
                return 20V.A0C;
            case 7:
            case 9:
            case 13:
                return 20V.A0A;
            case 8:
                return 20V.A05;
            case 10:
                return 20V.A0B;
            case 12:
                return 20V.A09;
            default:
                throw 18k.A1A();
        }
    }
}
