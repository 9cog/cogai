.class Ly4/b$a;
.super Ly4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly4/b;->b(Ljava/lang/String;)Ly4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ly4/b;


# direct methods
.method constructor <init>(Ly4/b;Ly4/b;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ly4/b$a;->c:Ly4/b;

    iput-object p3, p0, Ly4/b$a;->b:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p2, p1}, Ly4/b;-><init>(Ly4/b;Ly4/b$a;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/String;)Ly4/b;
    .locals 1

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "already specified useForNull"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
