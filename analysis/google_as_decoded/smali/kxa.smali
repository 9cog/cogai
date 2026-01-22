.class public final enum Lkxa;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lkxa;

.field private static final synthetic b:[Lkxa;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lkxa;

    .line 2
    .line 3
    invoke-direct {v0}, Lkxa;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lkxa;->a:Lkxa;

    .line 7
    .line 8
    filled-new-array {v0}, [Lkxa;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lkxa;->b:[Lkxa;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public static values()[Lkxa;
    .locals 1

    .line 1
    sget-object v0, Lkxa;->b:[Lkxa;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lkxa;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lkxa;

    .line 8
    .line 9
    return-object v0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
