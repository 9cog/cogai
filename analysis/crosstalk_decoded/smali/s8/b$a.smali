.class Ls8/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Ls8/b;


# direct methods
.method constructor <init>(Ls8/b;)V
    .locals 0

    iput-object p1, p0, Ls8/b$a;->e:Ls8/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)Z
    .locals 1

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lf9/o;->l(I[Ljava/lang/String;[I)Z

    const/4 p1, 0x1

    return p1
.end method
