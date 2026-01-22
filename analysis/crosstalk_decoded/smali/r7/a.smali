.class public final enum Lr7/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lr7/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Ls7/a;

.field private static final synthetic $VALUES:[Lr7/a;

.field public static final enum COROUTINE_SUSPENDED:Lr7/a;

.field public static final enum RESUMED:Lr7/a;

.field public static final enum UNDECIDED:Lr7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr7/a;

    const-string v1, "COROUTINE_SUSPENDED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lr7/a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lr7/a;->COROUTINE_SUSPENDED:Lr7/a;

    new-instance v0, Lr7/a;

    const-string v1, "UNDECIDED"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lr7/a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lr7/a;->UNDECIDED:Lr7/a;

    new-instance v0, Lr7/a;

    const-string v1, "RESUMED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lr7/a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lr7/a;->RESUMED:Lr7/a;

    invoke-static {}, Lr7/a;->g()[Lr7/a;

    move-result-object v0

    sput-object v0, Lr7/a;->$VALUES:[Lr7/a;

    invoke-static {v0}, Ls7/b;->a([Ljava/lang/Enum;)Ls7/a;

    move-result-object v0

    sput-object v0, Lr7/a;->$ENTRIES:Ls7/a;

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

.method private static final synthetic g()[Lr7/a;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lr7/a;

    sget-object v1, Lr7/a;->COROUTINE_SUSPENDED:Lr7/a;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lr7/a;->UNDECIDED:Lr7/a;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lr7/a;->RESUMED:Lr7/a;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lr7/a;
    .locals 1

    const-class v0, Lr7/a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lr7/a;

    return-object p0
.end method

.method public static values()[Lr7/a;
    .locals 1

    sget-object v0, Lr7/a;->$VALUES:[Lr7/a;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lr7/a;

    return-object v0
.end method
