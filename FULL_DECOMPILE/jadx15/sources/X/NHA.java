package X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rp.platform.metaai.rsys.voicestate.GenAIViewModels;
import com.facebook.rp.platform.metaai.rsys.voicestate.ImagineRawData;
import com.facebook.rp.platform.metaai.rsys.voicestate.ImagineViewModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.LLMResponse;
import com.facebook.rp.platform.metaai.rsys.voicestate.MediaItem;
import com.facebook.rp.platform.metaai.rsys.voicestate.MemoryDisclosure;
import com.facebook.rp.platform.metaai.rsys.voicestate.MemoryUpdate;
import com.facebook.rp.platform.metaai.rsys.voicestate.MemoryUpdateViewModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.MetaAiToastModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.NewMemory;
import com.facebook.rp.platform.metaai.rsys.voicestate.ReelsData;
import com.facebook.rp.platform.metaai.rsys.voicestate.ReelsViewModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.SearchViewModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.SourceItem;
import com.facebook.rp.platform.metaai.rsys.voicestate.StoredMemory;
import com.facebook.rp.platform.metaai.rsys.voicestate.TransparencyViewModel;
import com.facebook.rp.platform.metaai.rsys.voicestate.VisualCanvas;
import com.facebook.rp.platform.metaai.rsys.voicestate.VoiceNotification;
import com.facebook.rsys.metaaivoicestate.gen.GenAiBizAgentViewModel;
import com.facebook.rsys.metaaivoicestate.gen.GenAiTextPromptViewModel;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.PromptData;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.facebook.rsys.metaaivoicestate.gen.StandardizedResponseItem;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.components.voice.viewmodel.MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHA extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHA(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, 5Bx r8, int i, long j, boolean z) {
        super(2, r8);
        this.$t = i;
        this.A03 = obj2;
        this.A05 = obj;
        this.A06 = obj4;
        this.A01 = j;
        this.A04 = obj5;
        this.A08 = z;
        this.A02 = obj3;
        this.A07 = str;
    }

    public final 5Bx create(Object obj, 5Bx r14) {
        Object obj2;
        Object obj3;
        long j;
        Object obj4;
        Object obj5;
        boolean z;
        Object obj6;
        String str;
        int i;
        switch (this.$t) {
            case 0:
                obj3 = this.A06;
                obj2 = this.A05;
                j = this.A01;
                obj4 = this.A03;
                obj5 = this.A04;
                z = this.A08;
                obj6 = this.A02;
                str = this.A07;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A05;
                obj3 = this.A06;
                j = this.A01;
                obj4 = this.A03;
                obj5 = this.A04;
                z = this.A08;
                obj6 = this.A02;
                str = this.A07;
                i = 1;
                break;
            default:
                obj4 = this.A03;
                obj2 = this.A05;
                obj3 = this.A06;
                j = this.A01;
                obj5 = this.A04;
                z = this.A08;
                obj6 = this.A02;
                str = this.A07;
                i = 2;
                break;
        }
        return new NHA(obj2, obj4, obj6, obj3, obj5, str, r14, i, j, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:114:0x0228  */
    /* JADX WARN: Code duplicated, block: B:129:0x0254  */
    /* JADX WARN: Code duplicated, block: B:131:0x0258  */
    /* JADX WARN: Code duplicated, block: B:134:0x025d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0269  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:189:0x030c  */
    /* JADX WARN: Code duplicated, block: B:191:0x030f  */
    /* JADX WARN: Code duplicated, block: B:197:0x031a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0376  */
    /* JADX WARN: Code duplicated, block: B:228:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:232:0x03be  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:240:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:243:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:244:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:265:0x0448  */
    /* JADX WARN: Code duplicated, block: B:268:0x0450  */
    /* JADX WARN: Code duplicated, block: B:270:0x0454  */
    /* JADX WARN: Code duplicated, block: B:297:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:299:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:308:0x0500  */
    /* JADX WARN: Code duplicated, block: B:324:0x0532  */
    /* JADX WARN: Code duplicated, block: B:326:0x0536  */
    /* JADX WARN: Code duplicated, block: B:329:0x053e  */
    /* JADX WARN: Code duplicated, block: B:331:0x0545  */
    /* JADX WARN: Code duplicated, block: B:333:0x0559  */
    /* JADX WARN: Code duplicated, block: B:335:0x0574  */
    /* JADX WARN: Code duplicated, block: B:336:0x058a  */
    /* JADX WARN: Code duplicated, block: B:339:0x05a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:343:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:344:0x05b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:345:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:348:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:368:0x0654  */
    /* JADX WARN: Code duplicated, block: B:373:0x0674 A[Catch: Exception -> 0x06b9, TryCatch #3 {Exception -> 0x06b9, blocks: (B:369:0x065a, B:371:0x0667, B:373:0x0674, B:374:0x0678, B:376:0x0680, B:378:0x068c, B:380:0x0692, B:382:0x069a, B:384:0x06a4, B:386:0x06aa), top: B:580:0x065a }] */
    /* JADX WARN: Code duplicated, block: B:387:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:394:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:397:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:417:0x0760 A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:419:0x0764 A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:423:0x0779 A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:425:0x0781 A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:431:0x07b2 A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:433:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:434:0x07bd A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:437:0x07ca A[Catch: Exception -> 0x08a7, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:476:0x0881 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:478:0x08a1 A[Catch: Exception -> 0x08a7, TRY_LEAVE, TryCatch #4 {Exception -> 0x08a7, blocks: (B:407:0x072a, B:409:0x0732, B:411:0x073e, B:412:0x074a, B:414:0x0750, B:416:0x0758, B:420:0x076c, B:421:0x0773, B:423:0x0779, B:425:0x0781, B:427:0x078a, B:429:0x0792, B:431:0x07b2, B:434:0x07bd, B:435:0x07c4, B:437:0x07ca, B:439:0x07d2, B:441:0x07df, B:443:0x07e8, B:445:0x07f1, B:446:0x07f5, B:448:0x07fd, B:450:0x0806, B:451:0x080a, B:453:0x0813, B:454:0x0817, B:456:0x0820, B:457:0x0824, B:459:0x082d, B:460:0x0831, B:462:0x083c, B:475:0x085f, B:477:0x0883, B:417:0x0760, B:419:0x0764, B:478:0x08a1), top: B:582:0x072a }] */
    /* JADX WARN: Code duplicated, block: B:495:0x0912  */
    /* JADX WARN: Code duplicated, block: B:503:0x0931  */
    /* JADX WARN: Code duplicated, block: B:505:0x094a  */
    /* JADX WARN: Code duplicated, block: B:507:0x0956 A[PHI: r3
      0x0956: PHI (r3v47 com.facebook.rp.platform.metaai.rsys.voicestate.VisualCanvas) = 
      (r3v42 com.facebook.rp.platform.metaai.rsys.voicestate.VisualCanvas)
      (r3v76 com.facebook.rp.platform.metaai.rsys.voicestate.VisualCanvas)
     binds: [B:506:0x0954, B:496:0x0914] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:509:0x095a  */
    /* JADX WARN: Code duplicated, block: B:511:0x0966  */
    /* JADX WARN: Code duplicated, block: B:514:0x096e  */
    /* JADX WARN: Code duplicated, block: B:516:0x0972  */
    /* JADX WARN: Code duplicated, block: B:518:0x0976  */
    /* JADX WARN: Code duplicated, block: B:526:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:528:0x09ae A[PHI: r9
      0x09ae: PHI (r9v11 java.lang.String) = (r9v4 java.lang.String), (r9v12 java.lang.String) binds: [B:527:0x09ac, B:525:0x09a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:530:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:533:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:536:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:538:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:543:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:545:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:549:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:567:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:568:0x0ab7 A[PHI: r9
      0x0ab7: PHI (r9v5 java.lang.String) = (r9v4 java.lang.String), (r9v11 java.lang.String) binds: [B:527:0x09ac, B:529:0x09b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:569:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:570:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:619:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0667 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x064e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0936 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x06fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0718 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x085d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x0883 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x08ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x06e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x06e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x06e4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x085b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x0773 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x07d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x07c4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x05dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x05c6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003d A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:536:0x09eb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:568:0x0ab7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v44, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v63, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v66, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        String str;
        LLMResponse lLMResponse;
        ArrayList arrayListA0z;
        Object value;
        String str2;
        QJa qJaA0z;
        Iterator it;
        List listA0D;
        String str3;
        ArrayList arrayList;
        LLMResponse lLMResponse2;
        NRC nrc;
        String str4;
        N1L n1l;
        NRC nrc2;
        Integer num;
        GenAIViewModels genAIViewModels;
        MemoryUpdateViewModel memoryUpdateViewModel;
        MemoryUpdate memoryUpdate;
        NewMemory[] newMemoryArr;
        StoredMemory[] storedMemoryArr;
        MNJ mnj;
        MOC mocA01;
        MOC mocA02;
        LLMResponse lLMResponse3;
        MOD mod;
        CharSequence string;
        boolean z;
        PsiToolQueryPlan psiToolQueryPlan;
        VisualCanvas visualCanvasA00;
        Object value2;
        C5338Mmi c5338Mmi;
        String str5;
        String str6;
        String str7;
        boolean z2;
        boolean z3;
        C4855Mcm c4855Mcm;
        String str8;
        int i;
        VisualCanvas visualCanvas;
        C2549LeX c2549LeX;
        List listA1L;
        MetaAiBotContent metaAiBotContent;
        GenAiBizAgentViewModel genAiBizAgentViewModel;
        ArrayList arrayList2;
        MetaAiBotContent metaAiBotContent2;
        MIW miw;
        VisualCanvas visualCanvas2;
        MIW miw2;
        5Jf r4;
        Iterator it2;
        StandardizedResponseItem standardizedResponseItem;
        String str9;
        4de r9;
        int i2;
        JsonElement jsonElementA00;
        JsonArray asJsonArray;
        JsonElement jsonElementA01;
        ?? SingletonList;
        Iterator it3;
        MIW action;
        JsonObject jsonObject;
        JsonArray asJsonArray2;
        Iterator it4;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonArray asJsonArray3;
        ArrayList arrayListA0z2;
        Iterator it5;
        JsonElement jsonElementA02;
        JsonElement jsonElement2;
        String asString;
        JsonElement jsonElement3;
        String asString2;
        B1W b1wA01;
        String strA0y;
        Long lA0A;
        String str10;
        PsiToolRequest psiToolRequest;
        GenAIViewModels genAIViewModels2;
        TransparencyViewModel transparencyViewModel;
        String str11;
        Yoq yoq;
        Object value3;
        TurnMetaData turnMetaData;
        MetaAiUserContent metaAiUserContent;
        GenAIViewModels genAIViewModels3;
        ImagineViewModel imagineViewModel;
        ReelsViewModel reelsViewModel;
        SearchViewModel searchViewModel;
        String str12;
        int i3;
        SourceItem[] sourceItemArr;
        String[] strArr;
        ?? A0M;
        SourceItem[] sourceItemArr2;
        ArrayList arrayList3;
        ArrayList arrayListA10;
        String str13;
        C5152Mhr c5152Mhr;
        String string2;
        SourceItem[] sourceItemArr3;
        ReelsData[] reelsDataArr;
        List listA0M;
        String str14;
        ImagineRawData[] imagineRawDataArr;
        ImagineRawData imagineRawData;
        ArrayList arrayList4;
        MetaAiBotContent metaAiBotContent3;
        Object value4;
        MetaAiBotContent metaAiBotContent4;
        GenAiTextPromptViewModel genAiTextPromptViewModel;
        ArrayList arrayList5;
        MetaAiBotContent metaAiBotContent5;
        MetaAiBotContent metaAiBotContent6;
        MetaAiCaption metaAiCaption;
        MetaAiBotContent metaAiBotContent7;
        MetaAiCaption metaAiCaption2;
        MetaAiUserContent metaAiUserContent2;
        MetaAiCaption metaAiCaption3;
        MetaAiUserContent metaAiUserContent3;
        MetaAiCaption metaAiCaption4;
        Object value5;
        1HI r0;
        Object objCollect;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                LDY ldy = (LDY) this.A06;
                C4418MOt c4418MOt = (C4418MOt) this.A05;
                long j = this.A01;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A03;
                Function1 function1 = (Function1) this.A04;
                boolean z4 = this.A08;
                7HZ r20 = (7HZ) this.A02;
                String str15 = this.A07;
                long j2 = LDY.A0w;
                5Ch r1 = c4418MOt.A00;
                MetaAiVoiceState metaAiVoiceState = c4418MOt.A01;
                if (metaAiVoiceState != null && (metaAiUserContent3 = metaAiVoiceState.userContent) != null && (metaAiCaption4 = metaAiUserContent3.caption) != null && metaAiCaption4.text != null) {
                    Yoq yoq2 = ldy.A0c;
                    do {
                        value5 = yoq2.getValue();
                    } while (!yoq2.AYl(value5, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1048833, 2047, false, false, false, false, false, false, false, false, false, false)));
                }
                AbstractC4520MSx abstractC4520MSxA00 = AbstractC4947MeH.A00(r1, metaAiVoiceState);
                FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00(ldy.A07);
                if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                    fOAMessagingAiVoiceLoggerA00.markerPointVoiceSessionStatus(c4418MOt);
                }
                boolean z5 = ldy.A0p;
                String str16 = (!z5 || metaAiVoiceState == null || (metaAiUserContent2 = metaAiVoiceState.userContent) == null || (metaAiCaption3 = metaAiUserContent2.caption) == null) ? null : metaAiCaption3.text;
                if (!z5 || metaAiVoiceState == null || (metaAiBotContent7 = metaAiVoiceState.botContent) == null || (metaAiCaption2 = metaAiBotContent7.caption) == null) {
                    str = null;
                } else {
                    str = metaAiCaption2.text;
                    if (str != null && str.length() != 0 && !ldy.A0h) {
                        ldy.A0h = true;
                        if (fOAMessagingAiVoiceLoggerA00 != null) {
                            fOAMessagingAiVoiceLoggerA00.markerPointFirstCaptionFrameReceived();
                        }
                    }
                }
                String str17 = (!ldy.A0g || metaAiVoiceState == null || (metaAiBotContent6 = metaAiVoiceState.botContent) == null || (metaAiCaption = metaAiBotContent6.caption) == null) ? null : metaAiCaption.captionTimestamps;
                MetaAiVoiceState metaAiVoiceState2 = c4418MOt.A01;
                String str18 = (metaAiVoiceState2 == null || (metaAiBotContent5 = metaAiVoiceState2.botContent) == null) ? null : metaAiBotContent5.llmResponseContents;
                if (str18 != null) {
                    try {
                        lLMResponse = (LLMResponse) new Gson().A06(str18, LLMResponse.class);
                    } catch (Exception e) {
                        4de.A00.A03("LLMResponse", 0SF.A0b("Failed to parse LLMResponse: ", e.getMessage()), (Throwable) null);
                        lLMResponse = null;
                    }
                    break;
                } else {
                    lLMResponse = null;
                }
                if (metaAiVoiceState == null || (metaAiBotContent4 = metaAiVoiceState.botContent) == null || (genAiTextPromptViewModel = metaAiBotContent4.textPrompts) == null || (arrayList5 = genAiTextPromptViewModel.prompts) == null) {
                    arrayListA0z = QJa.A00;
                } else {
                    ArrayList arrayListA0z3 = 001.A0z();
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        String str19 = ((PromptData) it6.next()).text;
                        if (str19 != null) {
                            arrayListA0z3.add(str19);
                        }
                    }
                    arrayListA0z = 001.A0z();
                    Iterator it7 = arrayListA0z3.iterator();
                    while (it7.hasNext()) {
                        Dhj.A18(arrayListA0z, it7);
                    }
                }
                if (str16 != null) {
                    ldy.A0S.invoke();
                } else if (str != null && abstractC4520MSxA00.equals(C3912M4c.A00)) {
                    Yoq yoq3 = ldy.A0c;
                    do {
                        value = yoq3.getValue();
                    } while (!yoq3.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -257, 2047, false, false, false, false, false, false, false, false, false, false)));
                    ldy.A0R.invoke();
                }
                C3912M4c c3912M4c = C3912M4c.A00;
                if (abstractC4520MSxA00.equals(c3912M4c) && (str16 != null || str != null || lLMResponse != null)) {
                    ldy.A0O.invoke();
                    Yoq yoq4 = ldy.A0c;
                    do {
                        value4 = yoq4.getValue();
                    } while (!yoq4.AYl(value4, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -8193, 2047, false, false, false, true, false, false, false, false, false, false)));
                }
                Yoq yoq5 = ldy.A0c;
                String str20 = AbstractC1600L6t.A0f(yoq5).A0K;
                if (!abstractC4520MSxA00.equals(c3912M4c) || str == null) {
                    if (str16 == null) {
                    }
                    str2 = AbstractC1600L6t.A0f(yoq5).A0H;
                    if (!abstractC4520MSxA00.equals(C3910M4a.A00) || (str16 != null && !ldy.A0r)) {
                        str2 = null;
                    } else if (str != null) {
                        str2 = str;
                    }
                    qJaA0z = AbstractC1600L6t.A0f(yoq5).A0M;
                    if (str16 == null && !ldy.A0r) {
                        qJaA0z = QJa.A00;
                    } else if (str17 != null) {
                        List listA0D2 = 39F.A0D(str17, "|", 0);
                        qJaA0z = 001.A0z();
                        it = listA0D2.iterator();
                        while (it.hasNext()) {
                            String strA0n = 001.A0n(it);
                            listA0D = 39F.A0D(strA0n, ",", 0);
                            if (listA0D.size() < 4 && strA0n.length() > 4) {
                                try {
                                    long j3 = Long.parseLong(18k.A0y(listA0D, 0));
                                    long j4 = Long.parseLong(18k.A0y(listA0D, 1));
                                    int i4 = Integer.parseInt(18k.A0y(listA0D, 2));
                                    int i5 = Integer.parseInt(18k.A0y(listA0D, 3));
                                    C4417MOs c4417MOs = new C4417MOs();
                                    c4417MOs.A03 = j3;
                                    c4417MOs.A02 = j4;
                                    c4417MOs.A01 = i4;
                                    c4417MOs.A00 = i5;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qJaA0z.add(c4417MOs);
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                    }
                    String str21 = AbstractC1600L6t.A0f(yoq5).A0G;
                    if (metaAiVoiceState != null || (metaAiBotContent3 = metaAiVoiceState.botContent) == null) {
                        str3 = null;
                    } else {
                        str3 = metaAiBotContent3.otid;
                    }
                    if (str16 == null || (AbstractC4520MSx.A00(abstractC4520MSxA00) && str2 == null)) {
                        str3 = null;
                    } else if (str3 == null) {
                        str3 = str21;
                    }
                    if (str16 != null) {
                        lLMResponse = null;
                    } else if (lLMResponse == null) {
                        lLMResponse = ldy.A05;
                    }
                    ldy.A05 = lLMResponse;
                    if (metaAiVoiceState != null) {
                        arrayList4 = metaAiVoiceState.standardizedResponse;
                        arrayList = arrayList4;
                        if (arrayList4 != null || arrayList.isEmpty()) {
                            arrayList = null;
                        }
                    } else {
                        arrayList = null;
                    }
                    lLMResponse2 = ldy.A05;
                    nrc = null;
                    nrc = null;
                    nrc = null;
                    nrc = null;
                    arrayList3 = null;
                    nrc = null;
                    nrc = null;
                    if (lLMResponse2 != null && (genAIViewModels3 = lLMResponse2.genAIViewModels) != null) {
                        imagineViewModel = genAIViewModels3.imagineViewModel;
                        if (imagineViewModel != null || (imagineRawDataArr = imagineViewModel.imagineRawData) == null || (imagineRawData = (ImagineRawData) 18r.A04(imagineRawDataArr)) == null) {
                            reelsViewModel = genAIViewModels3.reelsViewModel;
                            if (reelsViewModel != null || (reelsDataArr = reelsViewModel.reelsData) == null || (listA0M = 18r.A0M(reelsDataArr)) == null) {
                                searchViewModel = genAIViewModels3.searchViewModel;
                                if (searchViewModel != null && ((str12 = searchViewModel.sourceUrl) != null || ((sourceItemArr3 = searchViewModel.sources) != null && sourceItemArr3.length != 0))) {
                                    boolean zA1T = 001.A1T(str12);
                                    NKM nkm = new NKM(ldy, 11);
                                    sourceItemArr = searchViewModel.sources;
                                    if (sourceItemArr != null || sourceItemArr.length == 0) {
                                        strArr = searchViewModel.faviconUri;
                                        if (strArr != null) {
                                            A0M = 18r.A0M(strArr);
                                        } else {
                                            A0M = 0;
                                        }
                                    } else {
                                        MediaItem[] mediaItemArr = searchViewModel.facepileFavicons;
                                        if (mediaItemArr != null) {
                                            A0M = 001.A0z();
                                            for (MediaItem mediaItem : mediaItemArr) {
                                                String strA00 = H1F.A00((Long) null, mediaItem.url, mediaItem.urlFallback);
                                                if (strA00 != null) {
                                                    Uri uriA04 = null;
                                                    try {
                                                        uriA04 = 09E.A04(strA00);
                                                        break;
                                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                                    }
                                                    if (uriA04 != null && (string2 = uriA04.toString()) != null) {
                                                        Dhi.A1F(string2, (AbstractCollection) A0M);
                                                    }
                                                }
                                            }
                                        } else {
                                            A0M = 0;
                                        }
                                    }
                                    sourceItemArr2 = searchViewModel.sources;
                                    if (sourceItemArr2 != null) {
                                        arrayListA10 = 001.A10(sourceItemArr2.length);
                                        for (SourceItem sourceItem : sourceItemArr2) {
                                            String str22 = sourceItem.title;
                                            String str23 = sourceItem.subtitle;
                                            Uri uriA05 = 09E.A04(sourceItem.url);
                                            str13 = sourceItem.faviconUrl;
                                            if (str13 == null) {
                                                c5152Mhr = null;
                                            } else {
                                                c5152Mhr = new C5152Mhr(str13, null, null, null, null, 0.0f, 0.0f, 0L);
                                            }
                                            arrayListA10.add(new C4831McN(uriA05, 0Rv.A0N, null, str22, str23, null, null, c5152Mhr, null, null));
                                        }
                                        arrayList3 = arrayListA10;
                                    }
                                    N1N n1n = new N1N();
                                    n1n.A00 = str12;
                                    n1n.A04 = zA1T;
                                    n1n.A03 = nkm;
                                    n1n.A01 = A0M;
                                    n1n.A02 = arrayList3;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    nrc = n1n;
                                }
                            } else if (!listA0M.isEmpty()) {
                                ArrayList<ReelsData> arrayListA0z4 = 001.A0z();
                                for (Object obj2 : listA0M) {
                                    ReelsData reelsData = (ReelsData) obj2;
                                    String str24 = reelsData.thumbnailUrl;
                                    if (str24 != null && (!QJX.A19(str24)) && (str14 = reelsData.reelsUrl) != null && (!QJX.A19(str14))) {
                                        arrayListA0z4.add(obj2);
                                    }
                                }
                                ArrayList arrayListA02 = 39B.A02(arrayListA0z4);
                                for (ReelsData reelsData2 : arrayListA0z4) {
                                    String str25 = reelsData2.reelsUrl;
                                    if (str25 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    String str26 = reelsData2.thumbnailUrl;
                                    if (str26 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    String str27 = reelsData2.author;
                                    String str28 = reelsData2.profilePictureUrl;
                                    N1M n1m = new N1M();
                                    n1m.A02 = str25;
                                    n1m.A03 = str26;
                                    n1m.A00 = str27;
                                    n1m.A01 = str28;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA02.add(n1m);
                                }
                                NIY niyA13 = AbstractC1600L6t.A13(ldy, 43);
                                N1K n1k = new N1K();
                                n1k.A00 = arrayListA02;
                                n1k.A01 = niyA13;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                nrc = n1k;
                            }
                        } else {
                            String str29 = imagineRawData.uri;
                            String str30 = imagineRawData.mediaType;
                            String str31 = imagineRawData.prompt;
                            String str32 = imagineRawData.temporaryHandle;
                            String str33 = imagineRawData.requestId;
                            String str34 = imagineRawData.responseId;
                            N1O n1o = new N1O();
                            n1o.A00 = str29;
                            n1o.A01 = str30;
                            n1o.A02 = str31;
                            n1o.A05 = str32;
                            n1o.A03 = str33;
                            n1o.A04 = str34;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            nrc = n1o;
                        }
                    }
                    if (((metaAiVoiceState != null || (metaAiUserContent = metaAiVoiceState.userContent) == null || metaAiUserContent.caption == null) && metaAiVoiceState == null) || (turnMetaData = metaAiVoiceState.turnMetaData) == null || (str4 = turnMetaData.turnUuid) == null || str4.length() <= 0) {
                        str4 = null;
                    }
                    LDY.A03(abstractC4520MSxA00, ldy, str16, str4, arrayList);
                    n1l = ldy.A09;
                    nrc2 = nrc;
                    if (n1l != null) {
                        nrc2 = n1l;
                    }
                    if (nrc2 != null) {
                        ldy.A0O.invoke();
                        yoq = ldy.A0c;
                        do {
                            value3 = yoq.getValue();
                        } while (!yoq.AYl(value3, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -8193, 2047, false, false, false, true, false, false, false, false, false, false)));
                    }
                    if (!(nrc2 instanceof N1O) || (nrc2 instanceof N1K) || (nrc2 instanceof N1L)) {
                        num = 0Rv.A00;
                    } else {
                        num = 0Rv.A01;
                    }
                    LLMResponse lLMResponse4 = ldy.A05;
                    if ((str16 == null && str16.length() != 0) || lLMResponse4 == null || (genAIViewModels = lLMResponse4.genAIViewModels) == null || (memoryUpdateViewModel = genAIViewModels.memoryUpdateViewModel) == null || (memoryUpdate = memoryUpdateViewModel.memoryUpdate) == null) {
                        mnj = null;
                    } else {
                        newMemoryArr = memoryUpdate.addedMemories;
                        boolean z6 = false;
                        if ((newMemoryArr == null && newMemoryArr.length != 0) || ((storedMemoryArr = memoryUpdate.removedMemories) != null && storedMemoryArr.length != 0)) {
                        }
                        MemoryDisclosure memoryDisclosure = memoryUpdateViewModel.memoryDisclosure;
                        String str35 = memoryDisclosure != null ? memoryDisclosure.disclosureText : null;
                        mnj = new MNJ();
                        mnj.A01 = z6;
                        mnj.A00 = str35;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    mocA01 = LDY.A01(lLMResponse4, "ai_studio_memory_update");
                    mocA02 = LDY.A01(ldy.A05, "ai_studio_memory_disclosure");
                    lLMResponse3 = ldy.A05;
                    mod = null;
                    if (lLMResponse3 != null && (genAIViewModels2 = lLMResponse3.genAIViewModels) != null && (transparencyViewModel = genAIViewModels2.transparencyViewModel) != null && (str11 = transparencyViewModel.adminText) != null && transparencyViewModel.ctaText != null && transparencyViewModel.ctaUrl != null) {
                        String strValueOf = String.valueOf(str11);
                        String strValueOf2 = String.valueOf(transparencyViewModel.ctaText);
                        String strValueOf3 = String.valueOf(transparencyViewModel.ctaUrl);
                        mod = new MOD();
                        mod.A00 = strValueOf;
                        mod.A01 = strValueOf2;
                        mod.A02 = strValueOf3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    if (str2 == null || str16 != null) {
                        ldy.A0G.A02 = true;
                    }
                    string = AbstractC1600L6t.A0f(yoq5).A0E;
                    boolean z7 = AbstractC1600L6t.A0f(yoq5).A0d;
                    z = c4418MOt.A03;
                    if ((str16 == null && str16.length() != 0) || !ldy.A0q || z7 || (!abstractC4520MSxA00.equals(M4Z.A00) && !AbstractC4520MSx.A00(abstractC4520MSxA00))) {
                        if (!(str16 == null || str16.length() == 0 || !(abstractC4520MSxA00.equals(M4Z.A00) || AbstractC4520MSx.A00(abstractC4520MSxA00))) || abstractC4520MSxA00.equals(c3912M4c) || abstractC4520MSxA00.equals(C3913M4d.A00)) {
                            string = null;
                        } else if (r1 instanceof C2549LeX) {
                            5Jf r3 = ldy.A0Y;
                            if (r3 != null) {
                                r3.AUe((CancellationException) null);
                            }
                            ldy.A0Y = null;
                            string = LDY.A00(lifecycleOwner, ldy, function1, j, z4);
                        }
                    }
                    if (abstractC4520MSxA00.equals(c3912M4c)) {
                        psiToolQueryPlan = AbstractC1600L6t.A0f(yoq5).A03;
                    } else if (metaAiVoiceState != null || (psiToolRequest = metaAiVoiceState.psiToolRequest) == null) {
                        psiToolQueryPlan = null;
                    } else {
                        psiToolQueryPlan = psiToolRequest.psiToolQueryPlan;
                    }
                    if (arrayList != null) {
                        arrayListA0z2 = 001.A0z();
                        for (Object obj3 : arrayList) {
                            str10 = ((StandardizedResponseItem) obj3).payload;
                            csz.A0Z(str10);
                            if (str10.length() > 0) {
                                arrayListA0z2.add(obj3);
                            }
                        }
                        it5 = arrayListA0z2.iterator();
                        while (it5.hasNext()) {
                            try {
                                String str36 = ((StandardizedResponseItem) it5.next()).payload;
                                csz.A0Z(str36);
                                jsonElementA02 = JsonParser.A00(str36);
                                if (jsonElementA02 instanceof JsonObject) {
                                    continue;
                                } else {
                                    JsonObject asJsonObject3 = jsonElementA02.getAsJsonObject();
                                    jsonElement2 = asJsonObject3.get("__typename");
                                    if (jsonElement2 != null) {
                                        asString = jsonElement2.getAsString();
                                    } else {
                                        asString = null;
                                    }
                                    if (VisualCanvas.NOTIFICATION_ACTION_TYPENAME.equals(asString) && (jsonElement3 = asJsonObject3.get(QJC.A00(504))) != null && (asString2 = jsonElement3.getAsString()) != null && (b1wA01 = 19A.A01(asString2, VisualCanvas.TIMEOUT_SECONDS_REGEX)) != null && (strA0y = 18k.A0y(b1wA01.A01(), 1)) != null && (lA0A = 39F.A0A(strA0y)) != null) {
                                        VoiceNotification.SessionTimeoutWarning sessionTimeoutWarning = new VoiceNotification.SessionTimeoutWarning(lA0A.longValue() * 1000);
                                        if (!sessionTimeoutWarning.equals(ldy.A06)) {
                                            ldy.A06 = sessionTimeoutWarning;
                                            1G9.A06(1vc.A00, NIA.A01(sessionTimeoutWarning, ldy, null, 23), AbstractC1600L6t.A15(ldy));
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                4de.A00.A05(VisualCanvas.TAG, "Failed to parse notification content", e2);
                            }
                        }
                    }
                    if (arrayList != null) {
                        it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                standardizedResponseItem = (StandardizedResponseItem) it2.next();
                                str9 = standardizedResponseItem.payload;
                                csz.A0Z(str9);
                                if (str9.length() != 0) {
                                    r9 = 4de.A00;
                                    r9.A03(VisualCanvas.TAG, 0SF.A0A(standardizedResponseItem.type, standardizedResponseItem.payload.length(), "Processing standardized response item type=", " payloadLen="), (Throwable) null);
                                    i2 = standardizedResponseItem.type;
                                    if (i2 == 3) {
                                        continue;
                                    } else if (i2 == 1 && i2 == 2) {
                                        r9.A03(VisualCanvas.TAG, "Skipping GRAPHQL_JSON item — requires Pando deserializer", (Throwable) null);
                                    } else {
                                        String str37 = standardizedResponseItem.payload;
                                        csz.A0Z(str37);
                                        try {
                                            jsonElementA01 = JsonParser.A00(str37);
                                            if ((jsonElementA01 instanceof JsonArray) || jsonElementA01.getAsJsonArray().elements.isEmpty()) {
                                                if (jsonElementA01 instanceof JsonObject) {
                                                    SingletonList = Collections.singletonList(jsonElementA01.getAsJsonObject());
                                                } else {
                                                    r9.A05(VisualCanvas.TAG, "UR payload is neither array nor object", (Throwable) null);
                                                }
                                                String str38 = standardizedResponseItem.payload;
                                                csz.A0Z(str38);
                                                try {
                                                    jsonElementA00 = JsonParser.A00(str38);
                                                    if (!(jsonElementA00 instanceof JsonArray) && !jsonElementA00.getAsJsonArray().elements.isEmpty() && (asJsonArray = jsonElementA00.getAsJsonArray().get(0).getAsJsonObject().getAsJsonArray("visual_canvas")) != null && !asJsonArray.elements.isEmpty()) {
                                                        Object objA05 = new Gson().A05(asJsonArray.get(0).getAsJsonObject(), VisualCanvas.class);
                                                        csz.A0a(objA05);
                                                        visualCanvasA00 = VisualCanvas.A00((VisualCanvas) objA05);
                                                        r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                                    }
                                                } catch (Exception e3) {
                                                    r9.A05(VisualCanvas.TAG, "Failed to parse VisualCanvas", e3);
                                                }
                                            } else {
                                                JsonArray<JsonElement> asJsonArray4 = jsonElementA01.getAsJsonArray();
                                                SingletonList = 001.A0z();
                                                for (JsonElement jsonElement4 : asJsonArray4) {
                                                    if (jsonElement4 != null) {
                                                        SingletonList.add(jsonElement4.getAsJsonObject());
                                                    }
                                                }
                                            }
                                            it3 = SingletonList.iterator();
                                            visualCanvasA00 = null;
                                            action = null;
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    jsonObject = (JsonObject) 18l.A0d(it3);
                                                    if (visualCanvasA00 == null && (asJsonArray3 = jsonObject.getAsJsonArray("visual_canvas")) != null && !asJsonArray3.elements.isEmpty()) {
                                                        Object objA06 = new Gson().A05(asJsonArray3.get(0).getAsJsonObject(), VisualCanvas.class);
                                                        csz.A0a(objA06);
                                                        visualCanvasA00 = VisualCanvas.A00((VisualCanvas) objA06);
                                                    }
                                                    if (action == null) {
                                                        asJsonArray2 = jsonObject.getAsJsonArray("sections");
                                                        if (asJsonArray2 == null) {
                                                            action = null;
                                                        } else {
                                                            it4 = asJsonArray2.iterator();
                                                            csz.A0a(it4);
                                                            while (true) {
                                                                if (it4.hasNext()) {
                                                                    jsonElement = (JsonElement) it4.next();
                                                                    if (jsonElement == null && (asJsonObject = jsonElement.getAsJsonObject().getAsJsonObject("view_model")) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("primitive")) != null) {
                                                                        JsonElement jsonElement5 = asJsonObject2.get("__typename");
                                                                        if (VisualCanvas.LINK_ACTION_TYPENAME.equals(jsonElement5 != null ? jsonElement5.getAsString() : null)) {
                                                                            JsonElement jsonElement6 = asJsonObject2.get("title");
                                                                            String asString3 = jsonElement6 != null ? jsonElement6.getAsString() : null;
                                                                            JsonElement jsonElement7 = asJsonObject2.get("action_label");
                                                                            String asString4 = jsonElement7 != null ? jsonElement7.getAsString() : null;
                                                                            JsonElement jsonElement8 = asJsonObject2.get("url");
                                                                            String asString5 = jsonElement8 != null ? jsonElement8.getAsString() : null;
                                                                            JsonElement jsonElement9 = asJsonObject2.get("category");
                                                                            MetaAiToastModel metaAiToastModel = new MetaAiToastModel(asString3, asString4, asString5, jsonElement9 != null ? jsonElement9.getAsString() : null);
                                                                            action = metaAiToastModel.getAction();
                                                                            if (action == null) {
                                                                                r9.A03(VisualCanvas.TAG, 002.A0N("Ignoring invalid GenAILinkActionPrimitive: ", metaAiToastModel), (Throwable) null);
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    }
                                                                } else {
                                                                    action = null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (visualCanvasA00 != null || action == null) {
                                                    }
                                                } else {
                                                    if (visualCanvasA00 != null) {
                                                        if (action != null) {
                                                        }
                                                    } else if (action != null) {
                                                        visualCanvasA00 = new VisualCanvas(null, null, null, null, null, null, null, null, null, null, null, action);
                                                    } else {
                                                        String str39 = standardizedResponseItem.payload;
                                                        csz.A0Z(str39);
                                                        jsonElementA00 = JsonParser.A00(str39);
                                                        if (!(jsonElementA00 instanceof JsonArray)) {
                                                            continue;
                                                        }
                                                    }
                                                    r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                                }
                                                visualCanvasA00 = VisualCanvas.copy$default(visualCanvasA00, null, null, null, null, null, null, null, null, null, null, null, action, 2047, null);
                                                r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                            }
                                        } catch (Exception e4) {
                                            r9.A05(VisualCanvas.TAG, "Failed to parse VisualCanvas from unified response payload", e4);
                                        }
                                    }
                                }
                            } else {
                                4de.A00.A03(VisualCanvas.TAG, 0SF.A0j("No VisualCanvas parsed from ", " standardized response items", arrayList.size()), (Throwable) null);
                                visualCanvasA00 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                                if (visualCanvasA00 != null) {
                                }
                            }
                            miw = visualCanvasA00.toastAction;
                            if (miw != null) {
                                visualCanvas2 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                                if (visualCanvas2 != null) {
                                    miw2 = visualCanvas2.toastAction;
                                } else {
                                    miw2 = null;
                                }
                                if (!miw.equals(miw2)) {
                                    if (miw instanceof C3880M1n) {
                                        throw 18k.A1A();
                                    }
                                    r4 = ldy.A0X;
                                    if (r4 != null) {
                                        r4.AUe((CancellationException) null);
                                    }
                                    ldy.A0c.getValue();
                                    ldy.A0X = 1G9.A04(ldy.A0M, new NHq(ldy, miw, (5Bx) null, 3), ViewModelKt.getViewModelScope(ldy));
                                }
                            }
                        }
                    } else {
                        visualCanvasA00 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                        if (visualCanvasA00 != null) {
                            miw = visualCanvasA00.toastAction;
                            if (miw != null) {
                                visualCanvas2 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                                if (visualCanvas2 != null) {
                                    miw2 = visualCanvas2.toastAction;
                                } else {
                                    miw2 = null;
                                }
                                if (!miw.equals(miw2)) {
                                    if (miw instanceof C3880M1n) {
                                        throw 18k.A1A();
                                    }
                                    r4 = ldy.A0X;
                                    if (r4 != null) {
                                        r4.AUe((CancellationException) null);
                                    }
                                    ldy.A0c.getValue();
                                    ldy.A0X = 1G9.A04(ldy.A0M, new NHq(ldy, miw, (5Bx) null, 3), ViewModelKt.getViewModelScope(ldy));
                                }
                            }
                        }
                    }
                    do {
                        value2 = yoq5.getValue();
                        c5338Mmi = (C5338Mmi) value2;
                        if (metaAiVoiceState != null || (metaAiBotContent2 = metaAiVoiceState.botContent) == null || (str5 = metaAiBotContent2.botSpeakerId) == null) {
                            str5 = ((C5338Mmi) ldy.A0e.getValue()).A0I;
                            if (metaAiVoiceState != null) {
                                MetaAiBotContent metaAiBotContent8 = metaAiVoiceState.botContent;
                                if (metaAiBotContent8 != null) {
                                }
                            }
                        } else {
                            MetaAiBotContent metaAiBotContent9 = metaAiVoiceState.botContent;
                            if (metaAiBotContent9 != null) {
                            }
                        }
                        str7 = str16;
                        if (((C5338Mmi) ldy.A0e.getValue()).A0e) {
                            str7 = null;
                        }
                        z2 = !z;
                        z3 = !c4418MOt.A02;
                        c4855Mcm = ldy.A0f;
                        str8 = (String) QJb.A0y(arrayListA0z);
                        MKW mkw = ldy.A08;
                        C3916M4g c3916M4g = C3916M4g.A00;
                        i = mkw.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0);
                        if (visualCanvasA00 != null) {
                            visualCanvas = 18m.A1V(visualCanvasA00.resetAll, true) ? null : visualCanvasA00;
                        }
                    } while (!yoq5.AYl(value2, C5338Mmi.A00(visualCanvas, psiToolQueryPlan, null, mocA02, mocA01, mod, abstractC4520MSxA00, mnj, nrc2, c5338Mmi, null, null, null, string, num, str5, str6, str3, str2, str7, str8, qJaA0z, null, c4855Mcm, i, 801765632, 694, false, z2, z3, false, false, false, false, false, false, false)));
                    if (r1 instanceof C2549LeX) {
                        LDY.A05(ldy);
                        InterfaceC6738NTg interfaceC6738NTg = ldy.A0D;
                        C2493Ld1 c2493Ld1 = ldy.A04;
                        N50.A00(r20, 4So.A02, null, (N50) interfaceC6738NTg, "conversation_auto_paused", c2493Ld1 != null ? c2493Ld1.A0T : null, 1, 36, Integer.MIN_VALUE);
                    }
                    c2549LeX = new C2549LeX();
                    c2549LeX.A02 = false;
                    c2549LeX.A03 = true;
                    c2549LeX.A04 = false;
                    c2549LeX.A00 = null;
                    c2549LeX.A01 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (r1.equals(c2549LeX)) {
                        ldy.A0N.invoke();
                    }
                    if (metaAiVoiceState != null || (metaAiBotContent = metaAiVoiceState.botContent) == null || (genAiBizAgentViewModel = metaAiBotContent.bizAgentViewModel) == null || (arrayList2 = genAiBizAgentViewModel.relatedProductIds) == null) {
                        listA1L = null;
                    } else {
                        listA1L = QJb.A1L(arrayList2);
                    }
                    if (str15 != null && str15.length() != 0 && listA1L != null && !listA1L.isEmpty()) {
                        1G9.A07(new NI3(listA1L, ldy, str15, null, 1), ViewModelKt.getViewModelScope(ldy));
                    }
                    return Unit.INSTANCE;
                }
                str20 = null;
                str16 = str20;
                str2 = AbstractC1600L6t.A0f(yoq5).A0H;
                if (!abstractC4520MSxA00.equals(C3910M4a.A00)) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                qJaA0z = AbstractC1600L6t.A0f(yoq5).A0M;
                if (str16 == null) {
                    if (str17 != null) {
                        List listA0D3 = 39F.A0D(str17, "|", 0);
                        qJaA0z = 001.A0z();
                        it = listA0D3.iterator();
                        while (it.hasNext()) {
                            String strA0n2 = 001.A0n(it);
                            listA0D = 39F.A0D(strA0n2, ",", 0);
                            if (listA0D.size() < 4) {
                            }
                        }
                    }
                } else if (str17 != null) {
                    List listA0D4 = 39F.A0D(str17, "|", 0);
                    qJaA0z = 001.A0z();
                    it = listA0D4.iterator();
                    while (it.hasNext()) {
                        String strA0n3 = 001.A0n(it);
                        listA0D = 39F.A0D(strA0n3, ",", 0);
                        if (listA0D.size() < 4) {
                        }
                    }
                }
                String str210 = AbstractC1600L6t.A0f(yoq5).A0G;
                if (metaAiVoiceState != null) {
                    str3 = null;
                } else {
                    str3 = null;
                }
                if (str16 == null) {
                    str3 = null;
                } else {
                    str3 = null;
                }
                if (str16 != null) {
                    lLMResponse = null;
                } else if (lLMResponse == null) {
                    lLMResponse = ldy.A05;
                }
                ldy.A05 = lLMResponse;
                if (metaAiVoiceState != null) {
                    arrayList4 = metaAiVoiceState.standardizedResponse;
                    arrayList = arrayList4;
                    if (arrayList4 != null) {
                        arrayList = null;
                    } else {
                        arrayList = null;
                    }
                } else {
                    arrayList = null;
                }
                lLMResponse2 = ldy.A05;
                nrc = null;
                nrc = null;
                nrc = null;
                nrc = null;
                arrayList3 = null;
                nrc = null;
                nrc = null;
                if (lLMResponse2 != null) {
                    imagineViewModel = genAIViewModels3.imagineViewModel;
                    if (imagineViewModel != null) {
                        reelsViewModel = genAIViewModels3.reelsViewModel;
                        if (reelsViewModel != null) {
                            searchViewModel = genAIViewModels3.searchViewModel;
                            if (searchViewModel != null) {
                                boolean zA1T2 = 001.A1T(str12);
                                NKM nkm2 = new NKM(ldy, 11);
                                sourceItemArr = searchViewModel.sources;
                                if (sourceItemArr != null) {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                } else {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                }
                                sourceItemArr2 = searchViewModel.sources;
                                if (sourceItemArr2 != null) {
                                    arrayListA10 = 001.A10(sourceItemArr2.length);
                                    while (i3 < r14) {
                                        String str211 = sourceItem.title;
                                        String str212 = sourceItem.subtitle;
                                        Uri uriA06 = 09E.A04(sourceItem.url);
                                        str13 = sourceItem.faviconUrl;
                                        if (str13 == null) {
                                            c5152Mhr = null;
                                        } else {
                                            c5152Mhr = new C5152Mhr(str13, null, null, null, null, 0.0f, 0.0f, 0L);
                                        }
                                        arrayListA10.add(new C4831McN(uriA06, 0Rv.A0N, null, str211, str212, null, null, c5152Mhr, null, null));
                                    }
                                    arrayList3 = arrayListA10;
                                }
                                N1N n1n2 = new N1N();
                                n1n2.A00 = str12;
                                n1n2.A04 = zA1T2;
                                n1n2.A03 = nkm2;
                                n1n2.A01 = A0M;
                                n1n2.A02 = arrayList3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                nrc = n1n2;
                            }
                        } else {
                            searchViewModel = genAIViewModels3.searchViewModel;
                            if (searchViewModel != null) {
                                boolean zA1T3 = 001.A1T(str12);
                                NKM nkm3 = new NKM(ldy, 11);
                                sourceItemArr = searchViewModel.sources;
                                if (sourceItemArr != null) {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                } else {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                }
                                sourceItemArr2 = searchViewModel.sources;
                                if (sourceItemArr2 != null) {
                                    arrayListA10 = 001.A10(sourceItemArr2.length);
                                    while (i3 < r14) {
                                        String str213 = sourceItem.title;
                                        String str214 = sourceItem.subtitle;
                                        Uri uriA07 = 09E.A04(sourceItem.url);
                                        str13 = sourceItem.faviconUrl;
                                        if (str13 == null) {
                                            c5152Mhr = null;
                                        } else {
                                            c5152Mhr = new C5152Mhr(str13, null, null, null, null, 0.0f, 0.0f, 0L);
                                        }
                                        arrayListA10.add(new C4831McN(uriA07, 0Rv.A0N, null, str213, str214, null, null, c5152Mhr, null, null));
                                    }
                                    arrayList3 = arrayListA10;
                                }
                                N1N n1n3 = new N1N();
                                n1n3.A00 = str12;
                                n1n3.A04 = zA1T3;
                                n1n3.A03 = nkm3;
                                n1n3.A01 = A0M;
                                n1n3.A02 = arrayList3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                nrc = n1n3;
                            }
                        }
                    } else {
                        reelsViewModel = genAIViewModels3.reelsViewModel;
                        if (reelsViewModel != null) {
                            searchViewModel = genAIViewModels3.searchViewModel;
                            if (searchViewModel != null) {
                                boolean zA1T4 = 001.A1T(str12);
                                NKM nkm4 = new NKM(ldy, 11);
                                sourceItemArr = searchViewModel.sources;
                                if (sourceItemArr != null) {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                } else {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                }
                                sourceItemArr2 = searchViewModel.sources;
                                if (sourceItemArr2 != null) {
                                    arrayListA10 = 001.A10(sourceItemArr2.length);
                                    while (i3 < r14) {
                                        String str215 = sourceItem.title;
                                        String str216 = sourceItem.subtitle;
                                        Uri uriA08 = 09E.A04(sourceItem.url);
                                        str13 = sourceItem.faviconUrl;
                                        if (str13 == null) {
                                            c5152Mhr = null;
                                        } else {
                                            c5152Mhr = new C5152Mhr(str13, null, null, null, null, 0.0f, 0.0f, 0L);
                                        }
                                        arrayListA10.add(new C4831McN(uriA08, 0Rv.A0N, null, str215, str216, null, null, c5152Mhr, null, null));
                                    }
                                    arrayList3 = arrayListA10;
                                }
                                N1N n1n4 = new N1N();
                                n1n4.A00 = str12;
                                n1n4.A04 = zA1T4;
                                n1n4.A03 = nkm4;
                                n1n4.A01 = A0M;
                                n1n4.A02 = arrayList3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                nrc = n1n4;
                            }
                        } else {
                            searchViewModel = genAIViewModels3.searchViewModel;
                            if (searchViewModel != null) {
                                boolean zA1T5 = 001.A1T(str12);
                                NKM nkm5 = new NKM(ldy, 11);
                                sourceItemArr = searchViewModel.sources;
                                if (sourceItemArr != null) {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                } else {
                                    strArr = searchViewModel.faviconUri;
                                    if (strArr != null) {
                                        A0M = 18r.A0M(strArr);
                                    } else {
                                        A0M = 0;
                                    }
                                }
                                sourceItemArr2 = searchViewModel.sources;
                                if (sourceItemArr2 != null) {
                                    arrayListA10 = 001.A10(sourceItemArr2.length);
                                    while (i3 < r14) {
                                        String str217 = sourceItem.title;
                                        String str218 = sourceItem.subtitle;
                                        Uri uriA09 = 09E.A04(sourceItem.url);
                                        str13 = sourceItem.faviconUrl;
                                        if (str13 == null) {
                                            c5152Mhr = null;
                                        } else {
                                            c5152Mhr = new C5152Mhr(str13, null, null, null, null, 0.0f, 0.0f, 0L);
                                        }
                                        arrayListA10.add(new C4831McN(uriA09, 0Rv.A0N, null, str217, str218, null, null, c5152Mhr, null, null));
                                    }
                                    arrayList3 = arrayListA10;
                                }
                                N1N n1n5 = new N1N();
                                n1n5.A00 = str12;
                                n1n5.A04 = zA1T5;
                                n1n5.A03 = nkm5;
                                n1n5.A01 = A0M;
                                n1n5.A02 = arrayList3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                nrc = n1n5;
                            }
                        }
                    }
                }
                if (metaAiVoiceState != null) {
                }
                str4 = null;
                LDY.A03(abstractC4520MSxA00, ldy, str16, str4, arrayList);
                n1l = ldy.A09;
                nrc2 = nrc;
                if (n1l != null) {
                    nrc2 = n1l;
                }
                if (nrc2 != null) {
                    ldy.A0O.invoke();
                    yoq = ldy.A0c;
                    do {
                        value3 = yoq.getValue();
                    } while (!yoq.AYl(value3, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -8193, 2047, false, false, false, true, false, false, false, false, false, false)));
                }
                if (nrc2 instanceof N1O) {
                    num = 0Rv.A00;
                } else {
                    num = 0Rv.A00;
                }
                LLMResponse lLMResponse5 = ldy.A05;
                if (str16 == null) {
                    newMemoryArr = memoryUpdate.addedMemories;
                    boolean z8 = false;
                    z8 = newMemoryArr == null ? true : true;
                    MemoryDisclosure memoryDisclosure2 = memoryUpdateViewModel.memoryDisclosure;
                    if (memoryDisclosure2 != null) {
                    }
                    mnj = new MNJ();
                    mnj.A01 = z8;
                    mnj.A00 = str35;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    newMemoryArr = memoryUpdate.addedMemories;
                    boolean z9 = false;
                    if (newMemoryArr == null) {
                    }
                    MemoryDisclosure memoryDisclosure3 = memoryUpdateViewModel.memoryDisclosure;
                    if (memoryDisclosure3 != null) {
                    }
                    mnj = new MNJ();
                    mnj.A01 = z9;
                    mnj.A00 = str35;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                mocA01 = LDY.A01(lLMResponse5, "ai_studio_memory_update");
                mocA02 = LDY.A01(ldy.A05, "ai_studio_memory_disclosure");
                lLMResponse3 = ldy.A05;
                mod = null;
                if (lLMResponse3 != null) {
                    String strValueOf4 = String.valueOf(str11);
                    String strValueOf5 = String.valueOf(transparencyViewModel.ctaText);
                    String strValueOf6 = String.valueOf(transparencyViewModel.ctaUrl);
                    mod = new MOD();
                    mod.A00 = strValueOf4;
                    mod.A01 = strValueOf5;
                    mod.A02 = strValueOf6;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (str2 == null) {
                    ldy.A0G.A02 = true;
                } else {
                    ldy.A0G.A02 = true;
                }
                string = AbstractC1600L6t.A0f(yoq5).A0E;
                boolean z10 = AbstractC1600L6t.A0f(yoq5).A0d;
                z = c4418MOt.A03;
                string = str16 == null ? ldy.A00.getString(z ? 2132029913 : 2132029915) : ldy.A00.getString(z ? 2132029913 : 2132029915);
                if (abstractC4520MSxA00.equals(c3912M4c)) {
                    psiToolQueryPlan = AbstractC1600L6t.A0f(yoq5).A03;
                } else if (metaAiVoiceState != null) {
                    psiToolQueryPlan = null;
                } else {
                    psiToolQueryPlan = null;
                }
                if (arrayList != null) {
                    arrayListA0z2 = 001.A0z();
                    while (r10.hasNext()) {
                        str10 = ((StandardizedResponseItem) obj3).payload;
                        csz.A0Z(str10);
                        if (str10.length() > 0) {
                            arrayListA0z2.add(obj3);
                        }
                    }
                    it5 = arrayListA0z2.iterator();
                    while (it5.hasNext()) {
                        String str310 = ((StandardizedResponseItem) it5.next()).payload;
                        csz.A0Z(str310);
                        jsonElementA02 = JsonParser.A00(str310);
                        if (jsonElementA02 instanceof JsonObject) {
                            JsonObject asJsonObject4 = jsonElementA02.getAsJsonObject();
                            jsonElement2 = asJsonObject4.get("__typename");
                            if (jsonElement2 != null) {
                                asString = jsonElement2.getAsString();
                            } else {
                                asString = null;
                            }
                            if (VisualCanvas.NOTIFICATION_ACTION_TYPENAME.equals(asString)) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (arrayList != null) {
                    it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            standardizedResponseItem = (StandardizedResponseItem) it2.next();
                            str9 = standardizedResponseItem.payload;
                            csz.A0Z(str9);
                            if (str9.length() != 0) {
                                r9 = 4de.A00;
                                r9.A03(VisualCanvas.TAG, 0SF.A0A(standardizedResponseItem.type, standardizedResponseItem.payload.length(), "Processing standardized response item type=", " payloadLen="), (Throwable) null);
                                i2 = standardizedResponseItem.type;
                                if (i2 == 3) {
                                    if (i2 == 1) {
                                    }
                                    String str311 = standardizedResponseItem.payload;
                                    csz.A0Z(str311);
                                    jsonElementA01 = JsonParser.A00(str311);
                                    if (jsonElementA01 instanceof JsonArray) {
                                        if (jsonElementA01 instanceof JsonObject) {
                                            SingletonList = Collections.singletonList(jsonElementA01.getAsJsonObject());
                                            it3 = SingletonList.iterator();
                                            visualCanvasA00 = null;
                                            action = null;
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    jsonObject = (JsonObject) 18l.A0d(it3);
                                                    if (visualCanvasA00 == null) {
                                                        Object objA07 = new Gson().A05(asJsonArray3.get(0).getAsJsonObject(), VisualCanvas.class);
                                                        csz.A0a(objA07);
                                                        visualCanvasA00 = VisualCanvas.A00((VisualCanvas) objA07);
                                                    }
                                                    if (action == null) {
                                                        asJsonArray2 = jsonObject.getAsJsonArray("sections");
                                                        if (asJsonArray2 == null) {
                                                            action = null;
                                                        } else {
                                                            it4 = asJsonArray2.iterator();
                                                            csz.A0a(it4);
                                                            while (true) {
                                                                if (it4.hasNext()) {
                                                                    jsonElement = (JsonElement) it4.next();
                                                                    if (jsonElement == null) {
                                                                    }
                                                                } else {
                                                                    action = null;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (visualCanvasA00 != null) {
                                                    }
                                                } else {
                                                    if (visualCanvasA00 != null) {
                                                        if (action != null) {
                                                        }
                                                    } else if (action != null) {
                                                        visualCanvasA00 = new VisualCanvas(null, null, null, null, null, null, null, null, null, null, null, action);
                                                    }
                                                    r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                                }
                                                visualCanvasA00 = VisualCanvas.copy$default(visualCanvasA00, null, null, null, null, null, null, null, null, null, null, null, action, 2047, null);
                                                r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                            }
                                        } else {
                                            r9.A05(VisualCanvas.TAG, "UR payload is neither array nor object", (Throwable) null);
                                        }
                                    } else if (jsonElementA01 instanceof JsonObject) {
                                        SingletonList = Collections.singletonList(jsonElementA01.getAsJsonObject());
                                        it3 = SingletonList.iterator();
                                        visualCanvasA00 = null;
                                        action = null;
                                        while (true) {
                                            if (it3.hasNext()) {
                                                jsonObject = (JsonObject) 18l.A0d(it3);
                                                if (visualCanvasA00 == null) {
                                                    Object objA08 = new Gson().A05(asJsonArray3.get(0).getAsJsonObject(), VisualCanvas.class);
                                                    csz.A0a(objA08);
                                                    visualCanvasA00 = VisualCanvas.A00((VisualCanvas) objA08);
                                                }
                                                if (action == null) {
                                                    asJsonArray2 = jsonObject.getAsJsonArray("sections");
                                                    if (asJsonArray2 == null) {
                                                        action = null;
                                                    } else {
                                                        it4 = asJsonArray2.iterator();
                                                        csz.A0a(it4);
                                                        while (true) {
                                                            if (it4.hasNext()) {
                                                                jsonElement = (JsonElement) it4.next();
                                                                if (jsonElement == null) {
                                                                }
                                                            } else {
                                                                action = null;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (visualCanvasA00 != null) {
                                                }
                                            } else {
                                                if (visualCanvasA00 != null) {
                                                    if (action != null) {
                                                    }
                                                } else if (action != null) {
                                                    visualCanvasA00 = new VisualCanvas(null, null, null, null, null, null, null, null, null, null, null, action);
                                                }
                                                r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                            }
                                            visualCanvasA00 = VisualCanvas.copy$default(visualCanvasA00, null, null, null, null, null, null, null, null, null, null, null, action, 2047, null);
                                            r9.A03(VisualCanvas.TAG, 0SF.A0m("Parsed VisualCanvas from type=", " hasToast=", standardizedResponseItem.type, visualCanvasA00.toastAction != null), (Throwable) null);
                                        }
                                    } else {
                                        r9.A05(VisualCanvas.TAG, "UR payload is neither array nor object", (Throwable) null);
                                    }
                                    String str312 = standardizedResponseItem.payload;
                                    csz.A0Z(str312);
                                    jsonElementA00 = JsonParser.A00(str312);
                                    if (!(jsonElementA00 instanceof JsonArray)) {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            4de.A00.A03(VisualCanvas.TAG, 0SF.A0j("No VisualCanvas parsed from ", " standardized response items", arrayList.size()), (Throwable) null);
                            visualCanvasA00 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                            if (visualCanvasA00 != null) {
                            }
                        }
                        miw = visualCanvasA00.toastAction;
                        if (miw != null) {
                            visualCanvas2 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                            if (visualCanvas2 != null) {
                                miw2 = visualCanvas2.toastAction;
                            } else {
                                miw2 = null;
                            }
                            if (!miw.equals(miw2)) {
                                if (miw instanceof C3880M1n) {
                                    throw 18k.A1A();
                                }
                                r4 = ldy.A0X;
                                if (r4 != null) {
                                    r4.AUe((CancellationException) null);
                                }
                                ldy.A0c.getValue();
                                ldy.A0X = 1G9.A04(ldy.A0M, new NHq(ldy, miw, (5Bx) null, 3), ViewModelKt.getViewModelScope(ldy));
                            }
                        }
                    }
                } else {
                    visualCanvasA00 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                    if (visualCanvasA00 != null) {
                        miw = visualCanvasA00.toastAction;
                        if (miw != null) {
                            visualCanvas2 = ((C5338Mmi) ldy.A0e.getValue()).A02;
                            if (visualCanvas2 != null) {
                                miw2 = visualCanvas2.toastAction;
                            } else {
                                miw2 = null;
                            }
                            if (!miw.equals(miw2)) {
                                if (miw instanceof C3880M1n) {
                                    throw 18k.A1A();
                                }
                                r4 = ldy.A0X;
                                if (r4 != null) {
                                    r4.AUe((CancellationException) null);
                                }
                                ldy.A0c.getValue();
                                ldy.A0X = 1G9.A04(ldy.A0M, new NHq(ldy, miw, (5Bx) null, 3), ViewModelKt.getViewModelScope(ldy));
                            }
                        }
                    }
                }
                do {
                    value2 = yoq5.getValue();
                    c5338Mmi = (C5338Mmi) value2;
                    if (metaAiVoiceState != null) {
                        str5 = ((C5338Mmi) ldy.A0e.getValue()).A0I;
                        if (metaAiVoiceState != null) {
                            MetaAiBotContent metaAiBotContent10 = metaAiVoiceState.botContent;
                            str6 = metaAiBotContent10 != null ? metaAiBotContent10.botSpeakerId : null;
                        }
                        str7 = str16;
                        if (((C5338Mmi) ldy.A0e.getValue()).A0e) {
                            str7 = null;
                        }
                        z2 = !z;
                        z3 = !c4418MOt.A02;
                        c4855Mcm = ldy.A0f;
                        str8 = (String) QJb.A0y(arrayListA0z);
                        MKW mkw2 = ldy.A08;
                        C3916M4g c3916M4g2 = C3916M4g.A00;
                        i = mkw2.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0);
                        if (visualCanvasA00 != null) {
                            if (18m.A1V(visualCanvasA00.resetAll, true)) {
                            }
                        }
                    } else {
                        str5 = ((C5338Mmi) ldy.A0e.getValue()).A0I;
                        if (metaAiVoiceState != null) {
                            MetaAiBotContent metaAiBotContent11 = metaAiVoiceState.botContent;
                            if (metaAiBotContent11 != null) {
                            }
                        }
                        str7 = str16;
                        if (((C5338Mmi) ldy.A0e.getValue()).A0e) {
                            str7 = null;
                        }
                        z2 = !z;
                        z3 = !c4418MOt.A02;
                        c4855Mcm = ldy.A0f;
                        str8 = (String) QJb.A0y(arrayListA0z);
                        MKW mkw3 = ldy.A08;
                        C3916M4g c3916M4g3 = C3916M4g.A00;
                        i = mkw3.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0);
                        if (visualCanvasA00 != null) {
                            if (18m.A1V(visualCanvasA00.resetAll, true)) {
                            }
                        }
                    }
                    str7 = str16;
                    if (((C5338Mmi) ldy.A0e.getValue()).A0e) {
                        str7 = null;
                    }
                    z2 = !z;
                    z3 = !c4418MOt.A02;
                    c4855Mcm = ldy.A0f;
                    str8 = (String) QJb.A0y(arrayListA0z);
                    MKW mkw4 = ldy.A08;
                    C3916M4g c3916M4g4 = C3916M4g.A00;
                    i = mkw4.A00.getSharedPreferences("MetaAIVoiceSessionImpressionCache", 0).getInt("voice_text_hints_impression_count", 0);
                    if (visualCanvasA00 != null) {
                        if (18m.A1V(visualCanvasA00.resetAll, true)) {
                        }
                    }
                } while (!yoq5.AYl(value2, C5338Mmi.A00(visualCanvas, psiToolQueryPlan, null, mocA02, mocA01, mod, abstractC4520MSxA00, mnj, nrc2, c5338Mmi, null, null, null, string, num, str5, str6, str3, str2, str7, str8, qJaA0z, null, c4855Mcm, i, 801765632, 694, false, z2, z3, false, false, false, false, false, false, false)));
                if (r1 instanceof C2549LeX) {
                    LDY.A05(ldy);
                    InterfaceC6738NTg interfaceC6738NTg2 = ldy.A0D;
                    C2493Ld1 c2493Ld2 = ldy.A04;
                    N50.A00(r20, 4So.A02, null, (N50) interfaceC6738NTg2, "conversation_auto_paused", c2493Ld2 != null ? c2493Ld2.A0T : null, 1, 36, Integer.MIN_VALUE);
                }
                c2549LeX = new C2549LeX();
                c2549LeX.A02 = false;
                c2549LeX.A03 = true;
                c2549LeX.A04 = false;
                c2549LeX.A00 = null;
                c2549LeX.A01 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (r1.equals(c2549LeX)) {
                    ldy.A0N.invoke();
                }
                if (metaAiVoiceState != null) {
                    listA1L = null;
                } else {
                    listA1L = null;
                }
                if (str15 != null) {
                    1G9.A07(new NI3(listA1L, ldy, str15, null, 1), ViewModelKt.getViewModelScope(ldy));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r0 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    1ww r5 = (1ww) this.A05;
                    Fuk fukBLH = r5.BLH();
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) r5;
                    39f r2 = 1wn.A01(new NIQ(2, null), fukBLH, (Scg) metaAiRsysSdkRealTimeSession.A0S.getValue(), ((C4342MLn) metaAiRsysSdkRealTimeSession.A0U.getValue()).A08, ((C4342MLn) metaAiRsysSdkRealTimeSession.A0U.getValue()).A07);
                    C6363NCm c6363NCm = new C6363NCm((LifecycleOwner) this.A03, (7HZ) this.A02, (LDY) this.A06, this.A07, (Function1) this.A04, this.A01, this.A08);
                    this.A00 = 1;
                    objCollect = r2.collect(c6363NCm, this);
                    if (objCollect == r0) {
                        return r0;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            default:
                r0 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.A03;
                    Lifecycle lifecycle = lifecycleOwner2.getLifecycle();
                    Lifecycle.State state = (Lifecycle.State) this.A05;
                    MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1 metaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1 = new MetaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1(lifecycleOwner2, (7HZ) this.A02, (LDY) this.A06, this.A07, null, (Function1) this.A04, this.A01, this.A08);
                    this.A00 = 1;
                    objCollect = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, metaAiVoiceSessionViewModel$onVoiceSessionFetched$newSessionObserverJob$1$1, this);
                    if (objCollect == r0) {
                        return r0;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
