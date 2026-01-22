.class public final enum Lh6/c$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/c$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lh6/c$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Ls7/a;

.field private static final synthetic $VALUES:[Lh6/c$a;

.field public static final Companion:Lh6/c$a$a;

.field public static final enum FILE:Lh6/c$a;

.field public static final enum IMAGE:Lh6/c$a;

.field public static final enum TEXT:Lh6/c$a;

.field public static final enum URL:Lh6/c$a;

.field public static final enum VIDEO:Lh6/c$a;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lh6/c$a;

    const-string v1, "IMAGE"

    const/4 v2, 0x0

    const-string v3, "image"

    invoke-direct {v0, v1, v2, v3}, Lh6/c$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lh6/c$a;->IMAGE:Lh6/c$a;

    new-instance v0, Lh6/c$a;

    const-string v1, "VIDEO"

    const/4 v2, 0x1

    const-string v3, "video"

    invoke-direct {v0, v1, v2, v3}, Lh6/c$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lh6/c$a;->VIDEO:Lh6/c$a;

    new-instance v0, Lh6/c$a;

    const-string v1, "TEXT"

    const/4 v2, 0x2

    const-string v3, "text"

    invoke-direct {v0, v1, v2, v3}, Lh6/c$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lh6/c$a;->TEXT:Lh6/c$a;

    new-instance v0, Lh6/c$a;

    const-string v1, "FILE"

    const/4 v2, 0x3

    const-string v3, "file"

    invoke-direct {v0, v1, v2, v3}, Lh6/c$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lh6/c$a;->FILE:Lh6/c$a;

    new-instance v0, Lh6/c$a;

    const-string v1, "URL"

    const/4 v2, 0x4

    const-string v3, "url"

    invoke-direct {v0, v1, v2, v3}, Lh6/c$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lh6/c$a;->URL:Lh6/c$a;

    invoke-static {}, Lh6/c$a;->g()[Lh6/c$a;

    move-result-object v0

    sput-object v0, Lh6/c$a;->$VALUES:[Lh6/c$a;

    invoke-static {v0}, Ls7/b;->a([Ljava/lang/Enum;)Ls7/a;

    move-result-object v0

    sput-object v0, Lh6/c$a;->$ENTRIES:Ls7/a;

    new-instance v0, Lh6/c$a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lh6/c$a$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Lh6/c$a;->Companion:Lh6/c$a$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lh6/c$a;->value:Ljava/lang/String;

    return-void
.end method

.method private static final synthetic g()[Lh6/c$a;
    .locals 3

    const/4 v0, 0x5

    new-array v0, v0, [Lh6/c$a;

    sget-object v1, Lh6/c$a;->IMAGE:Lh6/c$a;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lh6/c$a;->VIDEO:Lh6/c$a;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lh6/c$a;->TEXT:Lh6/c$a;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lh6/c$a;->FILE:Lh6/c$a;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lh6/c$a;->URL:Lh6/c$a;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lh6/c$a;
    .locals 1

    const-class v0, Lh6/c$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lh6/c$a;

    return-object p0
.end method

.method public static values()[Lh6/c$a;
    .locals 1

    sget-object v0, Lh6/c$a;->$VALUES:[Lh6/c$a;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lh6/c$a;

    return-object v0
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lh6/c$a;->value:Ljava/lang/String;

    return-object v0
.end method
