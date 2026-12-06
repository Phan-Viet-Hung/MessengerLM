package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import com.meta.metaai.shared.socialentity.data.SocialEntityProfileRepository;
import com.meta.metaai.stopgeneration.data.StopGenerationRepository;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;

/* JADX INFO: renamed from: X.NGc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6434NGc extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6434NGc(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A07 = obj;
    }

    public static void A00(Object obj, C6434NGc c6434NGc) {
        c6434NGc.A06 = obj;
        c6434NGc.A00 |= Integer.MIN_VALUE;
    }

    public static void A01(C6434NGc c6434NGc, int i) {
        c6434NGc.A01 = null;
        c6434NGc.A02 = null;
        c6434NGc.A03 = null;
        c6434NGc.A04 = null;
        c6434NGc.A05 = null;
        c6434NGc.A00 = i;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
                return ((RichResponseLatexInlineEntitySpanHandler) this.A07).A06(null, null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((ImagineEditCanvasNetworkService) this.A07).A04(null, null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((ImagineNetworkService) this.A07).A0A(null, null, this);
            case 3:
                return MetaAIRichTextComponentV2.A04(null, null, (MetaAIRichTextComponentV2) this.A07, null, this, null);
            case 4:
                return MetaAIRichTextComponentV2.A05(null, null, (MetaAIRichTextComponentV2) this.A07, null, this, null);
            case 5:
                return ((SocialEntityProfileRepository) this.A07).A00((MGZ) null, (String) null, this);
            case 6:
                return ((StopGenerationRepository) this.A07).A00(null, null, null, null, this);
            case 7:
                return ((WriteSuggestionsRepository) this.A07).A02(null, null, null, this);
            default:
                return ((WriteSuggestionsRepository) this.A07).A03(null, null, null, this);
        }
    }
}
