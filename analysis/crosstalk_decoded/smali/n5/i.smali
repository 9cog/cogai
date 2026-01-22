.class public final Ln5/i;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "Ljava/lang/Number;",
        ">;"
    }
.end annotation


# static fields
.field private static final b:Lk5/x;


# instance fields
.field private final a:Lk5/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lk5/u;->LAZILY_PARSED_NUMBER:Lk5/u;

    invoke-static {v0}, Ln5/i;->f(Lk5/v;)Lk5/x;

    move-result-object v0

    sput-object v0, Ln5/i;->b:Lk5/x;

    return-void
.end method

.method private constructor <init>(Lk5/v;)V
    .locals 0

    invoke-direct {p0}, Lk5/w;-><init>()V

    iput-object p1, p0, Ln5/i;->a:Lk5/v;

    return-void
.end method

.method public static e(Lk5/v;)Lk5/x;
    .locals 1

    sget-object v0, Lk5/u;->LAZILY_PARSED_NUMBER:Lk5/u;

    if-ne p0, v0, :cond_0

    sget-object p0, Ln5/i;->b:Lk5/x;

    return-object p0

    :cond_0
    invoke-static {p0}, Ln5/i;->f(Lk5/v;)Lk5/x;

    move-result-object p0

    return-object p0
.end method

.method private static f(Lk5/v;)Lk5/x;
    .locals 1

    new-instance v0, Ln5/i;

    invoke-direct {v0, p0}, Ln5/i;-><init>(Lk5/v;)V

    new-instance p0, Ln5/i$a;

    invoke-direct {p0, v0}, Ln5/i$a;-><init>(Ln5/i;)V

    return-object p0
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Ln5/i;->g(Ls5/a;)Ljava/lang/Number;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p0, p1, p2}, Ln5/i;->h(Ls5/c;Ljava/lang/Number;)V

    return-void
.end method

.method public g(Ls5/a;)Ljava/lang/Number;
    .locals 4

    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v0

    sget-object v1, Ln5/i$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    const/4 v2, 0x2

    if-eq v1, v2, :cond_1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lk5/r;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Expecting number, got: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "; at path "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ls5/a;->p()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lk5/r;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iget-object v0, p0, Ln5/i;->a:Lk5/v;

    invoke-interface {v0, p1}, Lk5/v;->g(Ls5/a;)Ljava/lang/Number;

    move-result-object p1

    return-object p1

    :cond_2
    invoke-virtual {p1}, Ls5/a;->K()V

    const/4 p1, 0x0

    return-object p1
.end method

.method public h(Ls5/c;Ljava/lang/Number;)V
    .locals 0

    invoke-virtual {p1, p2}, Ls5/c;->R(Ljava/lang/Number;)Ls5/c;

    return-void
.end method
