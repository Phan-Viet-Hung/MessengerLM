package X;

import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.socialcues.plugins.row.ThreadDetailsSocialCuesRow;
import com.facebook.messaging.socialcues.sheet.SocialCuePostBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl9 extends Vuw implements Function0 {
    public final /* synthetic */ String $authorId;
    public final /* synthetic */ String $authorName;
    public final /* synthetic */ String $imageUrl;
    public final /* synthetic */ int $position;
    public final /* synthetic */ IqT $socialCueData;
    public final /* synthetic */ String $title;
    public final /* synthetic */ String $url;
    public final /* synthetic */ ThreadDetailsSocialCuesRow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl9(IqT iqT, ThreadDetailsSocialCuesRow threadDetailsSocialCuesRow, String str, String str2, String str3, String str4, String str5, int i) {
        super(0);
        this.this$0 = threadDetailsSocialCuesRow;
        this.$position = i;
        this.$socialCueData = iqT;
        this.$title = str;
        this.$imageUrl = str2;
        this.$url = str3;
        this.$authorName = str4;
        this.$authorId = str5;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0044  */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        ThreadDetailsSocialCuesRow.A00(this.$socialCueData.A00, this.this$0, this.$position);
        190.A03(247357);
        ThreadDetailsSocialCuesRow threadDetailsSocialCuesRow = this.this$0;
        0YG r8 = threadDetailsSocialCuesRow.A01;
        ThreadKey threadKey = threadDetailsSocialCuesRow.A06;
        String str2 = this.$title;
        IqT iqT = this.$socialCueData;
        String str3 = iqT.A07;
        String str4 = this.$imageUrl;
        String str5 = this.$url;
        String str6 = iqT.A05;
        String str7 = iqT.A03;
        acO aco = iqT.A00;
        boolean zA1W = 001.A1W(aco, acO.A0B);
        String str8 = this.$authorName;
        String str9 = this.$authorId;
        Integer num = iqT.A01;
        List list = iqT.A09;
        if (aco != null) {
            switch (aco.ordinal()) {
                case TonePalette.NEUTRAL /* 1 */:
                case 3:
                case 5:
                case 6:
                case 7:
                case 9:
                case 10:
                case 13:
                    str = "life_event";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "birthday";
                    break;
                case 4:
                    str = "friendversary";
                    break;
                case 8:
                    str = "memory";
                    break;
                case 11:
                    str = "other";
                    break;
                case 12:
                    str = "post";
                    break;
                default:
                    str = null;
                    break;
            }
        } else {
            str = null;
        }
        csz.A0f(str2);
        csz.A0m(str8);
        csz.A0q(list, 12);
        String strA00 = Fv2.A00(214);
        if (r8.A0a(strA00) == null) {
            if (!r8.A1W() && !r8.A0B) {
                int i = zA1W ? 3084 : 3083;
                1cg r0 = BaseMigBottomSheetDialogFragment.A00;
                if (r8.A0a(strA00) == null) {
                    SocialCuePostBottomSheetFragment socialCuePostBottomSheetFragment = new SocialCuePostBottomSheetFragment();
                    Bundle bundleA0D = HqD.A0D(threadKey);
                    bundleA0D.putString("title", str2);
                    bundleA0D.putString("subtitle", str3);
                    bundleA0D.putString("image_url", str4);
                    bundleA0D.putString(Fv2.A00(62), str5);
                    bundleA0D.putString("post_id", str6);
                    bundleA0D.putString("event_id", str7);
                    bundleA0D.putString("author_name", str8);
                    bundleA0D.putString("author_id", str9);
                    bundleA0D.putStringArrayList(Fv2.A00(415), 001.A11(list));
                    bundleA0D.putInt("xma_content_type", i);
                    bundleA0D.putString("cue_type", str);
                    if (num != null) {
                        bundleA0D.putInt(7Bq.A00(113), num.intValue());
                    }
                    socialCuePostBottomSheetFragment.setArguments(bundleA0D);
                    socialCuePostBottomSheetFragment.A1L(r8, strA00);
                }
            } else if (str5 != null) {
                ThreadDetailsSocialCuesRow.A01(threadDetailsSocialCuesRow, str5);
            }
        }
        return Unit.INSTANCE;
    }
}
