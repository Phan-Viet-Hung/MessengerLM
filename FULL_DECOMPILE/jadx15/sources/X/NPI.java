package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPI extends Vuw implements fum {
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ boolean $enableLeftSideReactions;
    public final /* synthetic */ String $encodedStoryId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ Function1 $onInteractingChanged;
    public final /* synthetic */ Function0 $onReactionTrayOpened;
    public final /* synthetic */ Function0 $onStoryEngaged;
    public final /* synthetic */ fum $onStoryReactionChanged;
    public final /* synthetic */ CharSequence $reactingLabel;
    public final /* synthetic */ Xf5 $reactionSender;
    public final /* synthetic */ String $storyCardId;
    public final /* synthetic */ TbX $surfaceAttribution;
    public final /* synthetic */ boolean $useLikeAsDefaultReaction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPI(FbUserSession fbUserSession, Xf5 xf5, TbX tbX, MigColorScheme migColorScheme, CharSequence charSequence, String str, String str2, Function0 function0, Function0 function1, Function1 function2, fum fumVar, boolean z, boolean z2) {
        super(2);
        this.$onInteractingChanged = function2;
        this.$colorScheme = migColorScheme;
        this.$reactingLabel = charSequence;
        this.$useLikeAsDefaultReaction = z;
        this.$enableLeftSideReactions = z2;
        this.$onReactionTrayOpened = function0;
        this.$onStoryReactionChanged = fumVar;
        this.$encodedStoryId = str;
        this.$reactionSender = xf5;
        this.$fbUserSession = fbUserSession;
        this.$storyCardId = str2;
        this.$surfaceAttribution = tbX;
        this.$onStoryEngaged = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4, 0Up {
        View view = (View) obj;
        18l.A1V(18m.A1S(view, obj2), this.$onInteractingChanged);
        C6569NMr c6569NMrA03 = C6569NMr.A03(this.$onInteractingChanged, new 1xf(), 90);
        try {
            MigColorScheme migColorScheme = this.$colorScheme;
            CharSequence charSequence = this.$reactingLabel;
            C6569NMr c6569NMrA04 = C6569NMr.A03(obj2, c6569NMrA03, 89);
            boolean z = this.$useLikeAsDefaultReaction;
            boolean z2 = this.$enableLeftSideReactions;
            fum fumVar = this.$onStoryReactionChanged;
            String str = this.$encodedStoryId;
            Xf5 xf5 = this.$reactionSender;
            FbUserSession fbUserSession = this.$fbUserSession;
            String str2 = this.$storyCardId;
            Xfy.A05(view, migColorScheme, charSequence, c6569NMrA04, new NOX(this.$onStoryEngaged, xf5, fumVar, fbUserSession, this.$surfaceAttribution, c6569NMrA03, str, str2, 2), z, z2);
            Function0 function0 = this.$onReactionTrayOpened;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
            c6569NMrA03.invoke();
            0sS.A0O("CloseFriendsStoriesCardComponent", e, "Failed to show story reaction tray");
        }
        return Unit.INSTANCE;
    }
}
