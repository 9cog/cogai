.class public final Lz2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz2/a$a;,
        Lz2/a$g;,
        Lz2/a$f;,
        Lz2/a$b;,
        Lz2/a$c;,
        Lz2/a$d;,
        Lz2/a$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<O::",
        "Lz2/a$d;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Lz2/a$a;

.field private final b:Lz2/a$g;

.field private final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz2/a$a;Lz2/a$g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C::",
            "Lz2/a$f;",
            ">(",
            "Ljava/lang/String;",
            "Lz2/a$a<",
            "TC;TO;>;",
            "Lz2/a$g<",
            "TC;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Cannot construct an Api with a null ClientBuilder"

    invoke-static {p2, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "Cannot construct an Api with a null ClientKey"

    invoke-static {p3, v0}, Lb3/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lz2/a;->c:Ljava/lang/String;

    iput-object p2, p0, Lz2/a;->a:Lz2/a$a;

    iput-object p3, p0, Lz2/a;->b:Lz2/a$g;

    return-void
.end method


# virtual methods
.method public final a()Lz2/a$a;
    .locals 1

    iget-object v0, p0, Lz2/a;->a:Lz2/a$a;

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lz2/a;->c:Ljava/lang/String;

    return-object v0
.end method
