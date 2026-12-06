package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.marketplace.smartreply.v2.MarketplaceAutoReplyV2BottomSheet;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MtI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5648MtI implements 5HQ {
    public final int $t;
    public final Object A00;

    public C5648MtI(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    public final void Dt3(63B r6) {
        InterfaceC6898NZp interfaceC6898NZpB8A;
        String uri;
        NX5 nx5CQH;
        NX4 nx4AIX;
        Function1 function1;
        boolean zA1K;
        NVN nvnDdp;
        InterfaceC6776NUx interfaceC6776NUxCK1;
        InterfaceC6778NUz interfaceC6778NUzCK0;
        InterfaceC6774NUv interfaceC6774NUvCJz;
        InterfaceC6772NUt interfaceC6772NUtCJy;
        InterfaceC6770NUr interfaceC6770NUrCJx;
        InterfaceC6763NUk interfaceC6763NUkCOf;
        InterfaceC6762NUj interfaceC6762NUjAHU;
        Object value;
        C4737Map c4737Map;
        switch (this.$t) {
            case 0:
                csz.A0n(r6);
                ((655) this.A00).onSuccess(r6);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(r6);
                ((655) this.A00).onSuccess(r6);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((Function1) this.A00).invoke((Object) null);
                break;
            case 3:
                InterfaceC6764NUl interfaceC6764NUl = (InterfaceC6764NUl) HqB.A0X(r6);
                String strB4T = (interfaceC6764NUl == null || (interfaceC6763NUkCOf = interfaceC6764NUl.COf()) == null || (interfaceC6762NUjAHU = interfaceC6763NUkCOf.AHU()) == null) ? null : interfaceC6762NUjAHU.B4T();
                MarketplaceAutoReplyV2BottomSheet marketplaceAutoReplyV2BottomSheet = (MarketplaceAutoReplyV2BottomSheet) this.A00;
                marketplaceAutoReplyV2BottomSheet.A04 = 001.A1T(strB4T);
                MarketplaceAutoReplyV2BottomSheet.A03(marketplaceAutoReplyV2BottomSheet);
                break;
            case 4:
                InterfaceC6771NUs interfaceC6771NUs = (InterfaceC6771NUs) HqB.A0X(r6);
                if (interfaceC6771NUs == null || (interfaceC6770NUrCJx = interfaceC6771NUs.CJx()) == null) {
                    zA1K = false;
                } else {
                    zA1K = interfaceC6770NUrCJx.DBa();
                }
                function1 = (Function1) this.A00;
                18l.A1V(zA1K, function1);
                break;
            case 5:
                InterfaceC6773NUu interfaceC6773NUu = (InterfaceC6773NUu) HqB.A0X(r6);
                if (interfaceC6773NUu == null || (interfaceC6772NUtCJy = interfaceC6773NUu.CJy()) == null) {
                    zA1K = false;
                } else {
                    zA1K = interfaceC6772NUtCJy.DBa();
                }
                function1 = (Function1) this.A00;
                18l.A1V(zA1K, function1);
                break;
            case 6:
                InterfaceC6775NUw interfaceC6775NUw = (InterfaceC6775NUw) HqB.A0X(r6);
                if (interfaceC6775NUw == null || (interfaceC6774NUvCJz = interfaceC6775NUw.CJz()) == null) {
                    zA1K = false;
                } else {
                    zA1K = interfaceC6774NUvCJz.DBa();
                }
                function1 = (Function1) this.A00;
                18l.A1V(zA1K, function1);
                break;
            case 7:
                NV0 nv0 = (NV0) HqB.A0X(r6);
                if (nv0 == null || (interfaceC6778NUzCK0 = nv0.CK0()) == null) {
                    zA1K = false;
                } else {
                    zA1K = interfaceC6778NUzCK0.DBa();
                }
                function1 = (Function1) this.A00;
                18l.A1V(zA1K, function1);
                break;
            case 8:
                InterfaceC6777NUy interfaceC6777NUy = (InterfaceC6777NUy) HqB.A0X(r6);
                if (interfaceC6777NUy == null || (interfaceC6776NUxCK1 = interfaceC6777NUy.CK1()) == null) {
                    zA1K = false;
                } else {
                    zA1K = interfaceC6776NUxCK1.DBa();
                }
                function1 = (Function1) this.A00;
                18l.A1V(zA1K, function1);
                break;
            case 9:
                csz.A0n(r6);
                function1 = (Function1) this.A00;
                NVO nvo = (NVO) r6.Cue();
                zA1K = false;
                if (nvo != null && (nvnDdp = nvo.Ddp()) != null) {
                    zA1K = 18m.A1K(nvnDdp.DBa() ? 1 : 0, false);
                }
                18l.A1V(zA1K, function1);
                break;
            case 10:
                csz.A0n(r6);
                Yoq yoq = ((C4357MMh) this.A00).A07;
                KHP khp = new KHP();
                khp.A00 = r6;
                khp.A01 = null;
                AbstractC1602L6v.A1Q(yoq, null, khp);
                break;
            case 11:
                NX6 nx6 = (NX6) HqB.A0X(r6);
                MOJ moj = null;
                if (nx6 == null || (nx5CQH = nx6.CQH()) == null || (nx4AIX = nx5CQH.AIX()) == null) {
                    interfaceC6898NZpB8A = null;
                } else {
                    interfaceC6898NZpB8A = nx4AIX.B8A();
                    uri = interfaceC6898NZpB8A != null ? interfaceC6898NZpB8A.getUri() : null;
                    Function1 function2 = (Function1) this.A00;
                    if (uri != null) {
                        int width = interfaceC6898NZpB8A.getWidth();
                        int height = interfaceC6898NZpB8A.getHeight();
                        moj = new MOJ();
                        moj.A02 = uri;
                        moj.A01 = width;
                        moj.A00 = height;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    function2.invoke(moj);
                }
                Function1 function3 = (Function1) this.A00;
                if (uri != null) {
                    int width2 = interfaceC6898NZpB8A.getWidth();
                    int height2 = interfaceC6898NZpB8A.getHeight();
                    moj = new MOJ();
                    moj.A02 = uri;
                    moj.A01 = width2;
                    moj.A00 = height2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                function3.invoke(moj);
                break;
            default:
                Yoq yoq2 = ((LD6) this.A00).A02;
                do {
                    value = yoq2.getValue();
                    c4737Map = new C4737Map();
                    c4737Map.A00 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!yoq2.AYl(value, c4737Map));
                break;
        }
    }
}
