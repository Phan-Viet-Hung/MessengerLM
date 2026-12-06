package com.meta.metaai.imagine.creation.impl.ui.litho;

import X.04M;
import X.18k;
import X.1HI;
import X.1yl;
import X.2np;
import X.4nZ;
import X.5Bx;
import X.Fv7;
import X.Vuz;
import X.fum;
import android.content.Context;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.creation.impl.ui.litho.ImagineContentList$render$3", f = "ImagineContentList.kt", l = {202}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class ImagineContentList$render$3 extends Vuz implements fum {
    public final /* synthetic */ Context $androidContext;
    public final /* synthetic */ 2np $announcedGenerating;
    public final /* synthetic */ String $generatingAnnouncement;
    public final /* synthetic */ boolean $hasGeneratedResults;
    public final /* synthetic */ boolean $isGeneratingResults;
    public final /* synthetic */ String $readyAnnouncement;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineContentList$render$3(Context context, 2np r3, String str, String str2, 5Bx r6, boolean z, boolean z2) {
        super(2, r6);
        this.$isGeneratingResults = z;
        this.$announcedGenerating = r3;
        this.$androidContext = context;
        this.$generatingAnnouncement = str;
        this.$hasGeneratedResults = z2;
        this.$readyAnnouncement = str2;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        boolean z = this.$isGeneratingResults;
        2np r2 = this.$announcedGenerating;
        return new ImagineContentList$render$3(this.$androidContext, r2, this.$generatingAnnouncement, this.$readyAnnouncement, r10, z, this.$hasGeneratedResults);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Context context;
        String str;
        Object systemService;
        AccessibilityManager accessibilityManager;
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            boolean z = this.$isGeneratingResults;
            2np r0 = this.$announcedGenerating;
            if (z) {
                r0.A01();
                this.label = 1;
                if (1yl.A01(this, 1000L) == r3) {
                    return r3;
                }
            } else if (Fv7.A1a(r0)) {
                this.$announcedGenerating.A02();
                if (this.$hasGeneratedResults) {
                    context = this.$androidContext;
                    str = this.$readyAnnouncement;
                    systemService = context.getSystemService("accessibility");
                    if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && 4nZ.A02(accessibilityManager)) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                        accessibilityEventObtain.getText().add(str);
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        context = this.$androidContext;
        str = this.$generatingAnnouncement;
        systemService = context.getSystemService("accessibility");
        if (systemService instanceof AccessibilityManager) {
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain2.getText().add(str);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
        return Unit.INSTANCE;
    }
}
