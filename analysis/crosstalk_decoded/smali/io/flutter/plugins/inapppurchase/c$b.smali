.class synthetic Lio/flutter/plugins/inapppurchase/c$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$h;->values()[Lio/flutter/plugins/inapppurchase/e$h;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Lio/flutter/plugins/inapppurchase/c$b;->a:[I

    :try_start_0
    sget-object v1, Lio/flutter/plugins/inapppurchase/e$h;->ALTERNATIVE_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, Lio/flutter/plugins/inapppurchase/c$b;->a:[I

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$h;->USER_CHOICE_BILLING:Lio/flutter/plugins/inapppurchase/e$h;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, Lio/flutter/plugins/inapppurchase/c$b;->a:[I

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$h;->PLAY_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method
