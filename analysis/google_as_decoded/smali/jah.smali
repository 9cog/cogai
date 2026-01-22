.class public final enum Ljah;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Ljah;

.field private static final synthetic b:[Ljah;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljah;

    .line 2
    .line 3
    invoke-direct {v0}, Ljah;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ljah;->a:Ljah;

    .line 7
    .line 8
    filled-new-array {v0}, [Ljah;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Ljah;->b:[Ljah;

    .line 13
    .line 14
    invoke-static {v0}, Logl;->D([Ljava/lang/Enum;)Lofc;

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "PACKAGE_UNINSTALLED"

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

.method public static values()[Ljah;
    .locals 1

    .line 1
    sget-object v0, Ljah;->b:[Ljah;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ljah;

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
