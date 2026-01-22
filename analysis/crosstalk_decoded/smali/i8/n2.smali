.class final Li8/n2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq7/g$b;
.implements Lq7/g$c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lq7/g$b;",
        "Lq7/g$c<",
        "Li8/n2;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Li8/n2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li8/n2;

    invoke-direct {v0}, Li8/n2;-><init>()V

    sput-object v0, Li8/n2;->e:Li8/n2;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Lq7/g$c;)Lq7/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lq7/g$b;",
            ">(",
            "Lq7/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    invoke-static {p0, p1}, Lq7/g$b$a;->b(Lq7/g$b;Lq7/g$c;)Lq7/g$b;

    move-result-object p1

    return-object p1
.end method

.method public getKey()Lq7/g$c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq7/g$c<",
            "*>;"
        }
    .end annotation

    return-object p0
.end method

.method public i(Lq7/g$c;)Lq7/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g$c<",
            "*>;)",
            "Lq7/g;"
        }
    .end annotation

    invoke-static {p0, p1}, Lq7/g$b$a;->c(Lq7/g$b;Lq7/g$c;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public l(Lq7/g;)Lq7/g;
    .locals 0

    invoke-static {p0, p1}, Lq7/g$b$a;->d(Lq7/g$b;Lq7/g;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Ly7/p<",
            "-TR;-",
            "Lq7/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, Lq7/g$b$a;->a(Lq7/g$b;Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
