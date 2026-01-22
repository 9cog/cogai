.class public final enum Lio/flutter/plugins/inapppurchase/e$w;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/inapppurchase/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "w"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/flutter/plugins/inapppurchase/e$w;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/flutter/plugins/inapppurchase/e$w;

.field public static final enum FINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

.field public static final enum INFINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

.field public static final enum NON_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;


# instance fields
.field final index:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$w;

    const-string v1, "FINITE_RECURRING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$w;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$w;->FINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$w;

    const-string v1, "INFINITE_RECURRING"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$w;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$w;->INFINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    new-instance v0, Lio/flutter/plugins/inapppurchase/e$w;

    const-string v1, "NON_RECURRING"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/inapppurchase/e$w;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$w;->NON_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    invoke-static {}, Lio/flutter/plugins/inapppurchase/e$w;->g()[Lio/flutter/plugins/inapppurchase/e$w;

    move-result-object v0

    sput-object v0, Lio/flutter/plugins/inapppurchase/e$w;->$VALUES:[Lio/flutter/plugins/inapppurchase/e$w;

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

    iput p3, p0, Lio/flutter/plugins/inapppurchase/e$w;->index:I

    return-void
.end method

.method private static synthetic g()[Lio/flutter/plugins/inapppurchase/e$w;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lio/flutter/plugins/inapppurchase/e$w;

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$w;->FINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$w;->INFINITE_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/inapppurchase/e$w;->NON_RECURRING:Lio/flutter/plugins/inapppurchase/e$w;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/flutter/plugins/inapppurchase/e$w;
    .locals 1

    const-class v0, Lio/flutter/plugins/inapppurchase/e$w;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/flutter/plugins/inapppurchase/e$w;

    return-object p0
.end method

.method public static values()[Lio/flutter/plugins/inapppurchase/e$w;
    .locals 1

    sget-object v0, Lio/flutter/plugins/inapppurchase/e$w;->$VALUES:[Lio/flutter/plugins/inapppurchase/e$w;

    invoke-virtual {v0}, [Lio/flutter/plugins/inapppurchase/e$w;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/flutter/plugins/inapppurchase/e$w;

    return-object v0
.end method
