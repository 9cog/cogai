.class public final enum Lio/flutter/plugins/inapppurchase/e$p;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "p"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/flutter/plugins/inapppurchase/e$p;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/flutter/plugins/inapppurchase/e$p;

.field public static final enum INAPP:Lio/flutter/plugins/inapppurchase/e$p;

.field public static final enum SUBS:Lio/flutter/plugins/inapppurchase/e$p;


# instance fields
.field final index:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$p;

    const-string v1, "INAPP"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$p;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$p;->INAPP:Lio/flutter/plugins/inapppurchase/e$p;

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$p;

    const-string v1, "SUBS"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$p;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$p;->SUBS:Lio/flutter/plugins/inapppurchase/e$p;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$p;->g()[Lio/flutter/plugins/inapppurchase/e$p;

    move-result-object v0

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$p;->$VALUES:[Lio/flutter/plugins/inapppurchase/e$p;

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

    iput p3, p0, Lio/flutter/plugins/inapppurchase/e$p;->index:I

    return-void
.end method

.method private static synthetic g()[Lio/flutter/plugins/inapppurchase/e$p;
    .locals 3

    const/4 v0, 0x2

    new-array v0, v0, [Lio/flutter/plugins/inapppurchase/e$p;

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$p;->INAPP:Lio/flutter/plugins/inapppurchase/e$p;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$p;->SUBS:Lio/flutter/plugins/inapppurchase/e$p;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$p;
    .locals 1

    const-class v0, Lio/flutter/plugins/inapppurchase/e$p;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/flutter/plugins/inapppurchase/e$p;

    return-object p0
.end method

.method public static values()[Lio/flutter/plugins/inapppurchase/e$p;
    .locals 1

    sget-object v0, Lio/flutter/plugins/inapppurchase/e$p;->$VALUES:[Lio/flutter/plugins/inapppurchase/e$p;

    invoke-virtual {v0}, [Lio/flutter/plugins/inapppurchase/e$p;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/flutter/plugins/inapppurchase/e$p;

    return-object v0
.end method
