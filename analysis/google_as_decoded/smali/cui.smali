.class public final enum Lcui;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lcui;

.field private static final synthetic b:[Lcui;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcui;

    .line 2
    .line 3
    invoke-direct {v0}, Lcui;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcui;->a:Lcui;

    .line 7
    .line 8
    filled-new-array {v0}, [Lcui;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lcui;->b:[Lcui;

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
    const-string v0, "CALL_ANSWERED"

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

.method public static values()[Lcui;
    .locals 1

    .line 1
    sget-object v0, Lcui;->b:[Lcui;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcui;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcui;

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
