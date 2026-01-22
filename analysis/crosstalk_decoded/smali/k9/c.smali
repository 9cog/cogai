.class public Lk9/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lk9/c;


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lk9/c;
    .locals 1

    sget-object v0, Lk9/c;->a:Lk9/c;

    if-nez v0, :cond_0

    new-instance v0, Lk9/c;

    invoke-direct {v0}, Lk9/c;-><init>()V

    sput-object v0, Lk9/c;->a:Lk9/c;

    :cond_0
    sget-object v0, Lk9/c;->a:Lk9/c;

    return-object v0
.end method


# virtual methods
.method public b(Ljava/lang/Boolean;)Z
    .locals 0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public c(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z
    .locals 0

    if-nez p1, :cond_0

    invoke-virtual {p0, p2}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    :goto_0
    return p1
.end method
