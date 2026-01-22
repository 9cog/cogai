.class final Lk2/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Le5/d<",
        "Ln2/a;",
        ">;"
    }
.end annotation


# static fields
.field static final a:Lk2/a$a;

.field private static final b:Le5/c;

.field private static final c:Le5/c;

.field private static final d:Le5/c;

.field private static final e:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lk2/a$a;

    invoke-direct {v0}, Lk2/a$a;-><init>()V

    sput-object v0, Lk2/a$a;->a:Lk2/a$a;

    const-string v0, "window"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    invoke-static {}, Lh5/a;->b()Lh5/a;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lh5/a;->c(I)Lh5/a;

    move-result-object v1

    invoke-virtual {v1}, Lh5/a;->a()Lh5/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lk2/a$a;->b:Le5/c;

    const-string v0, "logSourceMetrics"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    invoke-static {}, Lh5/a;->b()Lh5/a;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Lh5/a;->c(I)Lh5/a;

    move-result-object v1

    invoke-virtual {v1}, Lh5/a;->a()Lh5/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lk2/a$a;->c:Le5/c;

    const-string v0, "globalMetrics"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    invoke-static {}, Lh5/a;->b()Lh5/a;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Lh5/a;->c(I)Lh5/a;

    move-result-object v1

    invoke-virtual {v1}, Lh5/a;->a()Lh5/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lk2/a$a;->d:Le5/c;

    const-string v0, "appNamespace"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    invoke-static {}, Lh5/a;->b()Lh5/a;

    move-result-object v1

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lh5/a;->c(I)Lh5/a;

    move-result-object v1

    invoke-virtual {v1}, Lh5/a;->a()Lh5/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lk2/a$a;->e:Le5/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ln2/a;

    check-cast p2, Le5/e;

    invoke-virtual {p0, p1, p2}, Lk2/a$a;->b(Ln2/a;Le5/e;)V

    return-void
.end method

.method public b(Ln2/a;Le5/e;)V
    .locals 2

    sget-object v0, Lk2/a$a;->b:Le5/c;

    invoke-virtual {p1}, Ln2/a;->d()Ln2/f;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lk2/a$a;->c:Le5/c;

    invoke-virtual {p1}, Ln2/a;->c()Ljava/util/List;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lk2/a$a;->d:Le5/c;

    invoke-virtual {p1}, Ln2/a;->b()Ln2/b;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lk2/a$a;->e:Le5/c;

    invoke-virtual {p1}, Ln2/a;->a()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    return-void
.end method
