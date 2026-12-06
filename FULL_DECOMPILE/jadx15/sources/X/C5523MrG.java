package X;

import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.threading.model.MetaAiThreadingChat;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.MrG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5523MrG implements 5yA {
    public final int $t;
    public final Object A00;

    public C5523MrG(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public boolean Ejf(MotionEvent motionEvent, RecyclerView recyclerView) {
        switch (this.$t) {
            case 0:
                boolean zA1Q = 18m.A1Q(recyclerView, motionEvent);
                hVW hvw = (hVW) this.A00;
                hvw.A0A = recyclerView;
                hvw.A06.onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked == zA1Q) {
                        MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem = hvw.A0C;
                        if (metaAiThreadingChatItem == null || hvw.A0I) {
                            return false;
                        }
                        hvw.A0E.invoke(metaAiThreadingChatItem);
                        hVW.A02(hvw);
                        return true;
                    }
                    if (actionMasked == 2) {
                        return hVW.A04(motionEvent, hvw);
                    }
                    if (actionMasked != 3) {
                        return false;
                    }
                }
                if (hvw.A0I) {
                    return false;
                }
                hVW.A02(hvw);
                return false;
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1U = 18m.A1U(recyclerView, motionEvent);
                if (motionEvent.getAction() != 0 || recyclerView.A0g() != 2) {
                    return zA1U;
                }
                C1731LCa c1731LCa = (C1731LCa) this.A00;
                float f = NestedScrollView.A0T;
                c1731LCa.A0L.A0u();
                c1731LCa.A0A = zA1U;
                c1731LCa.A08 = AbstractC1602L6v.A18(c1731LCa.A08);
                C1731LCa.A04(c1731LCa, 1000L);
                return zA1U;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(motionEvent, 1);
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0 || actionMasked2 == 1 || actionMasked2 == 3) {
                    WeakReference weakReference = bFv.A0l;
                    break;
                }
            default:
                return false;
        }
    }

    public void F1E(boolean z) {
    }

    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public void FCe(MotionEvent motionEvent, RecyclerView recyclerView) {
        hVW hvw;
        if (this.$t == 0) {
            csz.A0q(motionEvent, 1);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                hvw = (hVW) this.A00;
                if (hvw.A0I) {
                    return;
                }
            } else if (actionMasked == 1) {
                hvw = (hVW) this.A00;
                MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem = hvw.A0C;
                if (metaAiThreadingChatItem == null || hvw.A0I) {
                    return;
                } else {
                    hvw.A0E.invoke(metaAiThreadingChatItem);
                }
            } else {
                if (actionMasked == 2) {
                    hVW.A04(motionEvent, (hVW) this.A00);
                    return;
                }
                if (actionMasked != 3) {
                    return;
                }
                hvw = (hVW) this.A00;
                if (hvw.A0I) {
                    return;
                }
            }
            hVW.A02(hvw);
        }
    }
}
