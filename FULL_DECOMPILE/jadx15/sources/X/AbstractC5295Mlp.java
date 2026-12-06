package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineNetworkService;

/* JADX INFO: renamed from: X.Mlp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5295Mlp {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4245MHu A00(ImagineSource imagineSource) throws 0Up {
        switch (4HW.A03(imagineSource)) {
            case 0:
            case 96:
                return EnumC4245MHu.A0I;
            case TonePalette.NEUTRAL /* 1 */:
                return EnumC4245MHu.A08;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return EnumC4245MHu.A0q;
            case 3:
                return EnumC4245MHu.A0n;
            case 4:
                return EnumC4245MHu.A0k;
            case 5:
                return EnumC4245MHu.A0S;
            case 6:
            case 8:
            case 9:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 22:
            case 85:
                return EnumC4245MHu.A0b;
            case 7:
                return EnumC4245MHu.A0d;
            case 10:
            case 11:
                return EnumC4245MHu.A0i;
            case 18:
                return EnumC4245MHu.A0e;
            case 19:
                return EnumC4245MHu.A0c;
            case 20:
                return EnumC4245MHu.A0f;
            case 21:
                return EnumC4245MHu.A0Z;
            case 23:
            case 43:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 97:
                return EnumC4245MHu.A14;
            case 24:
                return EnumC4245MHu.A12;
            case 25:
            case 26:
            case 42:
            case 49:
            case 50:
            case 95:
                return EnumC4245MHu.A0B;
            case 27:
                return EnumC4245MHu.A0E;
            case 28:
            case 30:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 39:
            case 40:
            case 57:
            case 70:
            case 71:
            case 74:
            case 75:
                return EnumC4245MHu.A0r;
            case 29:
                return EnumC4245MHu.A0t;
            case 31:
                return EnumC4245MHu.A0w;
            case 35:
                return EnumC4245MHu.A0x;
            case 37:
                return EnumC4245MHu.A0G;
            case 41:
                return EnumC4245MHu.A09;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 45:
                return EnumC4245MHu.A0D;
            case 46:
                return EnumC4245MHu.A01;
            case 47:
                return EnumC4245MHu.A06;
            case 48:
                return EnumC4245MHu.A07;
            case 51:
                return EnumC4245MHu.A0N;
            case 52:
                return EnumC4245MHu.A0K;
            case 53:
                return EnumC4245MHu.A0J;
            case 54:
                return EnumC4245MHu.A0y;
            case 55:
                return EnumC4245MHu.A0z;
            case 56:
                return EnumC4245MHu.A0M;
            case 58:
            case 59:
                return EnumC4245MHu.A03;
            case 60:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 86:
            case 87:
            case 88:
                return EnumC4245MHu.A13;
            case 61:
                return EnumC4245MHu.A0s;
            case 62:
                return EnumC4245MHu.A10;
            case 63:
                return EnumC4245MHu.A05;
            case 64:
                return EnumC4245MHu.A04;
            case 65:
                return EnumC4245MHu.A0U;
            case 66:
                return EnumC4245MHu.A0v;
            case 67:
                return EnumC4245MHu.A0T;
            case 68:
                return EnumC4245MHu.A0u;
            case 69:
                return EnumC4245MHu.A15;
            case 72:
                return EnumC4245MHu.A11;
            case 73:
                return EnumC4245MHu.A0R;
            case 89:
                return EnumC4245MHu.A0a;
            default:
                throw 18k.A1A();
        }
    }

    public static String A01(ImagineSource imagineSource) {
        return A00(imagineSource).toString();
    }

    public static String A02(ImagineSource imagineSource) {
        if (A00(imagineSource) == EnumC4245MHu.A14) {
            return imagineSource.toString();
        }
        return null;
    }

    public static void A03(0K2 r2, ImagineSource imagineSource, String str) {
        r2.A9w("event_name", str);
        r2.A7o(A00(imagineSource), "surface");
    }

    public static void A04(GraphQlQueryParamSet graphQlQueryParamSet, ImagineNetworkService imagineNetworkService, String str) {
        graphQlQueryParamSet.A06(str, A00(imagineNetworkService.A03).toString());
        graphQlQueryParamSet.A06("surface_string_override", imagineNetworkService.A05);
    }
}
