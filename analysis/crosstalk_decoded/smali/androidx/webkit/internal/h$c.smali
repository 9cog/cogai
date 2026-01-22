.class Landroidx/webkit/internal/h$c;
.super Landroid/webkit/WebView$VisualStateCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/webkit/internal/h;->i(Landroid/webkit/WebView;JLb2/s$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lb2/s$a;


# direct methods
.method constructor <init>(Lb2/s$a;)V
    .locals 0

    iput-object p1, p0, Landroidx/webkit/internal/h$c;->a:Lb2/s$a;

    invoke-direct {p0}, Landroid/webkit/WebView$VisualStateCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public onComplete(J)V
    .locals 1

    iget-object v0, p0, Landroidx/webkit/internal/h$c;->a:Lb2/s$a;

    invoke-interface {v0, p1, p2}, Lb2/s$a;->onComplete(J)V

    return-void
.end method
