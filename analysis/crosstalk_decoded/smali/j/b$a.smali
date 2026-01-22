.class Lj/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj/b;->g(I)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lj/b;


# direct methods
.method constructor <init>(Lj/b;)V
    .locals 0

    iput-object p1, p0, Lj/b$a;->e:Lj/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lj/b$a;->e:Lj/b;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lj/b;->a(Z)V

    iget-object v0, p0, Lj/b$a;->e:Lj/b;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method
