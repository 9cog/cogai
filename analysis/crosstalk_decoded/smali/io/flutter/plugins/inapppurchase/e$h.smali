.class public final enum Lio/flutter/plugins/inapppurchase/e$h;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/flutter/plugins/inapppurchase/e$h;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/flutter/plugins/inapppurchase/e$h;

.field public static final enum ALTERNATIVE_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

.field public static final enum PLAY_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

.field public static final enum USER_CHOICE_BILLING:Lio/flutter/plugins/inapppurchase/e$h;


# instance fields
.field final index:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$h;

    const-string v1, "PLAY_BILLING_ONLY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$h;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$h;->PLAY_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$h;

    const-string v1, "ALTERNATIVE_BILLING_ONLY"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$h;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$h;->ALTERNATIVE_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$h;

    const-string v1, "USER_CHOICE_BILLING"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$h;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$h;->USER_CHOICE_BILLING:Lio/flutter/plugins/inapppurchase/e$h;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$h;->g()[Lio/flutter/plugins/inapppurchase/e$h;

    move-result-object v0

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$h;->$VALUES:[Lio/flutter/plugins/inapppurchase/e$h;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lio/flutter/plugins/inapppurchase/e$h;->index:I

    return-void
.end method

.method private static synthetic g()[Lio/flutter/plugins/inapppurchase/e$h;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lio/flutter/plugins/inapppurchase/e$h;

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$h;->PLAY_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$h;->ALTERNATIVE_BILLING_ONLY:Lio/flutter/plugins/inapppurchase/e$h;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$h;->USER_CHOICE_BILLING:Lio/flutter/plugins/inapppurchase/e$h;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$h;
    .locals 1

    const-class v0, Lio/flutter/plugins/inapppurchase/e$h;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/flutter/plugins/inapppurchase/e$h;

    return-object p0
.end method

.method public static values()[Lio/flutter/plugins/inapppurchase/e$h;
    .locals 1

    sget-object v0, Lio/flutter/plugins/inapppurchase/e$h;->$VALUES:[Lio/flutter/plugins/inapppurchase/e$h;

    invoke-virtual {v0}, [Lio/flutter/plugins/inapppurchase/e$h;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/flutter/plugins/inapppurchase/e$h;

    return-object v0
.end method
