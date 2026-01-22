.class Landroidx/webkit/internal/l1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/webkit/internal/l1;->onRendererUnresponsive(Landroid/webkit/WebView;Ljava/lang/reflect/InvocationHandler;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lb2/v;

.field final synthetic f:Landroid/webkit/WebView;

.field final synthetic g:Lb2/u;

.field final synthetic h:Landroidx/webkit/internal/l1;


# direct methods
.method constructor <init>(Landroidx/webkit/internal/l1;Lb2/v;Landroid/webkit/WebView;Lb2/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Landroidx/webkit/internal/l1$a;->h:Landroidx/webkit/internal/l1;

    iput-object p2, p0, Landroidx/webkit/internal/l1$a;->e:Lb2/v;

    iput-object p3, p0, Landroidx/webkit/internal/l1$a;->f:Landroid/webkit/WebView;

    iput-object p4, p0, Landroidx/webkit/internal/l1$a;->g:Lb2/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Landroidx/webkit/internal/l1$a;->e:Lb2/v;

    iget-object v1, p0, Landroidx/webkit/internal/l1$a;->f:Landroid/webkit/WebView;

    iget-object v2, p0, Landroidx/webkit/internal/l1$a;->g:Lb2/u;

    invoke-virtual {v0, v1, v2}, Lb2/v;->onRenderProcessUnresponsive(Landroid/webkit/WebView;Lb2/u;)V

    return-void
.end method
