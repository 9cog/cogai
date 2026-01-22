.class final Lj2/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Le5/d<",
        "Lj2/k;",
        ">;"
    }
.end annotation


# static fields
.field static final a:Lj2/b$c;

.field private static final b:Le5/c;

.field private static final c:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lj2/b$c;

    invoke-direct {v0}, Lj2/b$c;-><init>()V

    sput-object v0, Lj2/b$c;->a:Lj2/b$c;

    const-string v0, "clientType"

    invoke-static {v0}, Le5/c;->d(Ljava/lang/String;)Le5/c;

    move-result-object v0

    sput-object v0, Lj2/b$c;->b:Le5/c;

    const-string v0, "androidClientInfo"

    invoke-static {v0}, Le5/c;->d(Ljava/lang/String;)Le5/c;

    move-result-object v0

    sput-object v0, Lj2/b$c;->c:Le5/c;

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

    check-cast p1, Lj2/k;

    check-cast p2, Le5/e;

    invoke-virtual {p0, p1, p2}, Lj2/b$c;->b(Lj2/k;Le5/e;)V

    return-void
.end method

.method public b(Lj2/k;Le5/e;)V
    .locals 2

    sget-object v0, Lj2/b$c;->b:Le5/c;

    invoke-virtual {p1}, Lj2/k;->c()Lj2/k$b;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lj2/b$c;->c:Le5/c;

    invoke-virtual {p1}, Lj2/k;->b()Lj2/a;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    return-void
.end method
