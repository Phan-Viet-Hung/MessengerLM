package com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment;

import X.04M;
import X.18k;
import X.1HI;
import X.1yl;
import X.5Bx;
import X.Vuz;
import X.fum;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import app.hushmessenger.extension.TonePalette;
import com.facebook.resources.ui.FbLinearLayout;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment$showLoadingStateView$2", f = "GeneratedThemeCreationFragment.kt", l = {1618}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class GeneratedThemeCreationFragment$showLoadingStateView$2 extends Vuz implements fum {
    public final /* synthetic */ RuntimeShader $loadingStateBackgroundShader;
    public final /* synthetic */ FbLinearLayout $loadingStateShaderView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneratedThemeCreationFragment$showLoadingStateView$2(RuntimeShader runtimeShader, FbLinearLayout fbLinearLayout, 5Bx r4) {
        super(2, r4);
        this.$loadingStateBackgroundShader = runtimeShader;
        this.$loadingStateShaderView = fbLinearLayout;
    }

    public final 5Bx create(Object obj, 5Bx r5) {
        return new GeneratedThemeCreationFragment$showLoadingStateView$2(this.$loadingStateBackgroundShader, this.$loadingStateShaderView, r5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r4 = 1HI.A02;
        int i = this.label;
        if (i != 0 && i != 1) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        do {
            this.$loadingStateBackgroundShader.setFloatUniform("iTime", (System.currentTimeMillis() % 100000) / 1000.0f);
            this.$loadingStateShaderView.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.$loadingStateBackgroundShader, "background"));
            this.label = 1;
        } while (1yl.A01(this, 10L) != r4);
        return r4;
    }
}
