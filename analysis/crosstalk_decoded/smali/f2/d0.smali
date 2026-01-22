.class public final enum Lf2/d0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lf2/d0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lf2/d0;

.field public static final enum disabled:Lf2/d0;

.field public static final enum enabled:Lf2/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lf2/d0;

    const-string v1, "disabled"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lf2/d0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lf2/d0;->disabled:Lf2/d0;

    new-instance v0, Lf2/d0;

    const-string v1, "enabled"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lf2/d0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lf2/d0;->enabled:Lf2/d0;

    invoke-static {}, Lf2/d0;->g()[Lf2/d0;

    move-result-object v0

    sput-object v0, Lf2/d0;->$VALUES:[Lf2/d0;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method private static synthetic g()[Lf2/d0;
    .locals 3

    const/4 v0, 0x2

    new-array v0, v0, [Lf2/d0;

    sget-object v1, Lf2/d0;->disabled:Lf2/d0;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lf2/d0;->enabled:Lf2/d0;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lf2/d0;
    .locals 1

    const-class v0, Lf2/d0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lf2/d0;

    return-object p0
.end method

.method public static values()[Lf2/d0;
    .locals 1

    sget-object v0, Lf2/d0;->$VALUES:[Lf2/d0;

    invoke-virtual {v0}, [Lf2/d0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lf2/d0;

    return-object v0
.end method
