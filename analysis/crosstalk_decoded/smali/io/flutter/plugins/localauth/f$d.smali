.class public final enum Lio/flutter/plugins/localauth/f$d;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/plugins/localauth/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/flutter/plugins/localauth/f$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_ALREADY_IN_PROGRESS:Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_LOCKED_OUT_PERMANENTLY:Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_LOCKED_OUT_TEMPORARILY:Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_NOT_AVAILABLE:Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_NOT_ENROLLED:Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_NOT_FRAGMENT_ACTIVITY:Lio/flutter/plugins/localauth/f$d;

.field public static final enum ERROR_NO_ACTIVITY:Lio/flutter/plugins/localauth/f$d;

.field public static final enum FAILURE:Lio/flutter/plugins/localauth/f$d;

.field public static final enum SUCCESS:Lio/flutter/plugins/localauth/f$d;


# instance fields
.field final index:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "SUCCESS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->SUCCESS:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "FAILURE"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->FAILURE:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_ALREADY_IN_PROGRESS"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_ALREADY_IN_PROGRESS:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_NO_ACTIVITY"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_NO_ACTIVITY:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_NOT_FRAGMENT_ACTIVITY"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_NOT_FRAGMENT_ACTIVITY:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_NOT_AVAILABLE"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_NOT_AVAILABLE:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_NOT_ENROLLED"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_NOT_ENROLLED:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_LOCKED_OUT_TEMPORARILY"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_LOCKED_OUT_TEMPORARILY:Lio/flutter/plugins/localauth/f$d;

    new-instance v0, Lio/flutter/plugins/localauth/f$d;

    const-string v1, "ERROR_LOCKED_OUT_PERMANENTLY"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2, v2}, Lio/flutter/plugins/localauth/f$d;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->ERROR_LOCKED_OUT_PERMANENTLY:Lio/flutter/plugins/localauth/f$d;

    invoke-static {}, Lio/flutter/plugins/localauth/f$d;->g()[Lio/flutter/plugins/localauth/f$d;

    move-result-object v0

    sput-object v0, Lio/flutter/plugins/localauth/f$d;->$VALUES:[Lio/flutter/plugins/localauth/f$d;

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

    iput p3, p0, Lio/flutter/plugins/localauth/f$d;->index:I

    return-void
.end method

.method private static synthetic g()[Lio/flutter/plugins/localauth/f$d;
    .locals 3

    const/16 v0, 0x9

    new-array v0, v0, [Lio/flutter/plugins/localauth/f$d;

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->SUCCESS:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->FAILURE:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_ALREADY_IN_PROGRESS:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_NO_ACTIVITY:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_NOT_FRAGMENT_ACTIVITY:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_NOT_AVAILABLE:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_NOT_ENROLLED:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_LOCKED_OUT_TEMPORARILY:Lio/flutter/plugins/localauth/f$d;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/plugins/localauth/f$d;->ERROR_LOCKED_OUT_PERMANENTLY:Lio/flutter/plugins/localauth/f$d;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/flutter/plugins/localauth/f$d;
    .locals 1

    const-class v0, Lio/flutter/plugins/localauth/f$d;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/flutter/plugins/localauth/f$d;

    return-object p0
.end method

.method public static values()[Lio/flutter/plugins/localauth/f$d;
    .locals 1

    sget-object v0, Lio/flutter/plugins/localauth/f$d;->$VALUES:[Lio/flutter/plugins/localauth/f$d;

    invoke-virtual {v0}, [Lio/flutter/plugins/localauth/f$d;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/flutter/plugins/localauth/f$d;

    return-object v0
.end method
