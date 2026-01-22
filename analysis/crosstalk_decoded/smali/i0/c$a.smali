.class public final Li0/c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Li0/a;

.field private b:Li0/d;

.field private c:Li0/b;

.field private d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Li0/a;->c:Li0/a;

    iput-object v0, p0, Li0/c$a;->a:Li0/a;

    const/4 v0, 0x0

    iput-object v0, p0, Li0/c$a;->b:Li0/d;

    iput-object v0, p0, Li0/c$a;->c:Li0/b;

    const/4 v0, 0x0

    iput v0, p0, Li0/c$a;->d:I

    return-void
.end method

.method private constructor <init>(Li0/c;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Li0/a;->c:Li0/a;

    iput-object v0, p0, Li0/c$a;->a:Li0/a;

    const/4 v0, 0x0

    iput-object v0, p0, Li0/c$a;->b:Li0/d;

    iput-object v0, p0, Li0/c$a;->c:Li0/b;

    const/4 v0, 0x0

    iput v0, p0, Li0/c$a;->d:I

    invoke-virtual {p1}, Li0/c;->b()Li0/a;

    move-result-object v0

    iput-object v0, p0, Li0/c$a;->a:Li0/a;

    invoke-virtual {p1}, Li0/c;->d()Li0/d;

    move-result-object v0

    iput-object v0, p0, Li0/c$a;->b:Li0/d;

    invoke-virtual {p1}, Li0/c;->c()Li0/b;

    move-result-object v0

    iput-object v0, p0, Li0/c$a;->c:Li0/b;

    invoke-virtual {p1}, Li0/c;->a()I

    move-result p1

    iput p1, p0, Li0/c$a;->d:I

    return-void
.end method

.method public static b(Li0/c;)Li0/c$a;
    .locals 1

    new-instance v0, Li0/c$a;

    invoke-direct {v0, p0}, Li0/c$a;-><init>(Li0/c;)V

    return-object v0
.end method


# virtual methods
.method public a()Li0/c;
    .locals 5

    new-instance v0, Li0/c;

    iget-object v1, p0, Li0/c$a;->a:Li0/a;

    iget-object v2, p0, Li0/c$a;->b:Li0/d;

    iget-object v3, p0, Li0/c$a;->c:Li0/b;

    iget v4, p0, Li0/c$a;->d:I

    invoke-direct {v0, v1, v2, v3, v4}, Li0/c;-><init>(Li0/a;Li0/d;Li0/b;I)V

    return-object v0
.end method

.method public c(I)Li0/c$a;
    .locals 0

    iput p1, p0, Li0/c$a;->d:I

    return-object p0
.end method

.method public d(Li0/a;)Li0/c$a;
    .locals 0

    iput-object p1, p0, Li0/c$a;->a:Li0/a;

    return-object p0
.end method

.method public e(Li0/b;)Li0/c$a;
    .locals 0

    iput-object p1, p0, Li0/c$a;->c:Li0/b;

    return-object p0
.end method

.method public f(Li0/d;)Li0/c$a;
    .locals 0

    iput-object p1, p0, Li0/c$a;->b:Li0/d;

    return-object p0
.end method
