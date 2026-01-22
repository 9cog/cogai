.class public final synthetic Lbzx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/AttributionDialogActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/AttributionDialogActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbzx;->a:Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/AttributionDialogActivity;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lbzx;->a:Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/AttributionDialogActivity;

    .line 7
    .line 8
    const-class v0, Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/s/KeyboardSuggestionsSettingsActivity;

    .line 9
    .line 10
    invoke-virtual {p1, p0, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const/high16 v0, 0x18000000

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/AttributionDialogActivity;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
